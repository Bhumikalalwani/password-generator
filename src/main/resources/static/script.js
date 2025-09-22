document.addEventListener('DOMContentLoaded', function() {
    // Get DOM elements
    const passwordOutput = document.getElementById('passwordOutput');
    const passwordLength = document.getElementById('passwordLength');
    const uppercaseCheckbox = document.getElementById('uppercase');
    const lowercaseCheckbox = document.getElementById('lowercase');
    const numbersCheckbox = document.getElementById('numbers');
    const specialCheckbox = document.getElementById('special');
    const generateButton = document.getElementById('generateButton');
    const copyButton = document.getElementById('copyButton');

    // Generate password
    generateButton.addEventListener('click', function() {
        const requestData = {
            length: parseInt(passwordLength.value),
            includeUpperCase: uppercaseCheckbox.checked,
            includeLowerCase: lowercaseCheckbox.checked,
            includeNumbers: numbersCheckbox.checked,
            includeSpecialChars: specialCheckbox.checked
        };

        fetch('/api/password/generate', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(requestData)
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    passwordOutput.value = data.password;
                    passwordOutput.classList.add('success');
                } else {
                    alert(data.message);
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Error generating password. Please try again.');
            });
    });

    // Copy password
    copyButton.addEventListener('click', function() {
        if (passwordOutput.value) {
            passwordOutput.select();
            document.execCommand('copy');
            alert('Password copied to clipboard!');
        } else {
            alert('Generate a password first!');
        }
    });

    // Validate password length
    passwordLength.addEventListener('input', function() {
        if (this.value < 4) {
            this.value = 4;
        } else if (this.value > 50) {
            this.value = 50;
        }
    });

    // Ensure at least one option is selected
    function validateOptions() {
        const isValid = uppercaseCheckbox.checked ||
            lowercaseCheckbox.checked ||
            numbersCheckbox.checked ||
            specialCheckbox.checked;
        generateButton.disabled = !isValid;
        return isValid;
    }

    // Add validation to checkboxes
    [uppercaseCheckbox, lowercaseCheckbox, numbersCheckbox, specialCheckbox].forEach(checkbox => {
        checkbox.addEventListener('change', validateOptions);
    });
});