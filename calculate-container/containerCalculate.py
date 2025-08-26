from flask import Flask, request, jsonify

app = Flask(__name__)

@app.route('/multiply', methods=['POST'])
def multiply():
    data = request.get_json()
    x = data.get("x")
    y = data.get("y")
    return jsonify({"result": x * y})

if __name__ == '__main__':
    # Bind to all interfaces so it can be accessed externally
    app.run(host='0.0.0.0', port=5000, debug=True)
