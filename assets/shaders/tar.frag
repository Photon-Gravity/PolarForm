#define HIGHP

//shades of tar
#define S1 vec3(29.0, 24.0, 17.0) / 255.0
#define S2 vec3(49.0, 42.0, 31.0) / 255.0
#define NSCALE 100.0 / 2.0

uniform sampler2D u_texture;
uniform sampler2D u_noise;

uniform vec2 u_campos;
uniform vec2 u_resolution;
uniform float u_time;

varying vec2 v_texCoords;

void main(){
    vec2 c = v_texCoords.xy;
    vec2 coords = vec2(c.x * u_resolution.x + u_campos.x, c.y * u_resolution.y + u_campos.y);

    float btime = u_time / 10000.0;
    float wave = abs(0.5 * sin(coords.x * 0.5) + 0.5 * sin(coords.y * 0.5) + 0.6 * sin(0.5 * coords.x)* sin(0.5 * coords.y) + sin(0.25 * coords.x+coords.y)) / 30.0;
    float noise = wave + (texture2D(u_noise, (coords) / NSCALE + vec2(btime) * vec2(-0.2, 0.8)).r + texture2D(u_noise, (coords) / NSCALE + vec2(btime * 1.1) * vec2(0.8, -1.0)).r) / 2.0;
    vec4 color = texture2D(u_texture, c);

    if(noise > 0.54){
        color.rgb = S2;
    }else if (noise > 0.49){
        color.rgb = S1;
    }

    gl_FragColor = color;
}