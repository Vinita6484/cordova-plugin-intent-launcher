var exec = require('cordova/exec');

exports.launch = function (url, success, error) {
    exec(success, error, "IntentLauncher", "launch", [url]);
};