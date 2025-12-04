import React, { type InputHTMLAttributes, type ReactNode } from 'react';
import './Input.css';

interface InputProps extends InputHTMLAttributes<HTMLInputElement> {
    label?: string;
    icon?: ReactNode;
    error?: string;
    fullWidth?: boolean;
    interactiveIcon?: boolean;
}

const Input: React.FC<InputProps> = ({
    label,
    icon,
    error,
    fullWidth = false,
    interactiveIcon = false,
    className = '',
    ...props
}) => {
    return (
        <div className={`input-wrapper ${fullWidth ? 'full-width' : ''} ${className}`}>
            {label && <label className="input-label">{label}</label>}
            <div className={`input-container ${error ? 'input-error' : ''}`}>
                {icon && (
                    <span className={`input-icon ${interactiveIcon ? 'interactive' : ''}`}>
                        {icon}
                    </span>
                )}
                <input
                    className={`input-field ${icon ? (interactiveIcon ? 'with-interactive-icon' : 'with-icon') : ''}`}
                    {...props}
                />
            </div>
            {error && <span className="input-error-message">{error}</span>}
        </div>
    );
};

export default Input;
