function doSave(){
	var saveDTO={};
	saveDTO.aae001 = document.all.aae001.value;
	save(saveDTO,saveSuccess,null);
}

function saveSuccess(){
	alert("年度结转成功！");
}

function isNumber(){
	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字和.，规定出现的第一个字符不准为.   
    if (!re.test(document.all.aae001.value)){
       alert("请输入正确的年度：如'2007'");
       return false;
    }	
}

