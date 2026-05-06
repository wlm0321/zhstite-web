
function clear(){
	odin.reset();
}




//除法函数，用来得到精确的除法结果 
//说明：javascript的除法结果会有误差，在两个浮点数相除的时候会比较明显。这个函数返回较为精确的除法结果。 
//调用：accDiv(arg1,arg2) 
//返回值：arg1除以arg2的精确结果

function accDiv(arg1,arg2){ 
var t1=0,t2=0,r1,r2; 
try{t1=arg1.toString().split(".")[1].length}catch(e){} 
try{t2=arg2.toString().split(".")[1].length}catch(e){} 
with(Math){ 
r1=Number(arg1.toString().replace(".","")) 
r2=Number(arg2.toString().replace(".","")) 
return (r1/r2)*pow(10,t2-t1); 
} 
} 
//给Number类型增加一个div方法，调用起来更加方便。 
Number.prototype.div = function (arg){ 
return accDiv(this, arg); 
} 
//乘法函数，用来得到精确的乘法结果 
//说明：javascript的乘法结果会有误差，在两个浮点数相乘的时候会比较明显。这个函数返回较为精确的乘法结果。 
//调用：accMul(arg1,arg2) 
//返回值：arg1乘以arg2的精确结果 
function accMul(arg1,arg2) 
{ 
var m=0,s1=arg1.toString(),s2=arg2.toString(); 
try{m+=s1.split(".")[1].length}catch(e){} 
try{m+=s2.split(".")[1].length}catch(e){} 
return Number(s1.replace(".",""))*Number(s2.replace(".",""))/Math.pow(10,m) 
} 
//给Number类型增加一个mul方法，调用起来更加方便。 
Number.prototype.mul = function (arg){ 
return accMul(arg, this); 
} 
//加法函数，用来得到精确的加法结果 
//说明：javascript的加法结果会有误差，在两个浮点数相加的时候会比较明显。这个函数返回较为精确的加法结果。 
//调用：accAdd(arg1,arg2) 
//返回值：arg1加上arg2的精确结果 
function accAdd(arg1,arg2){ 
var r1,r2,m; 
try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
m=Math.pow(10,Math.max(r1,r2)) 
return (arg1*m+arg2*m)/m 
} 
//给Number类型增加一个add方法，调用起来更加方便。 
Number.prototype.add = function (arg){ 
return accAdd(arg,this); 
}


function Subtr(arg1,arg2){
     var r1,r2,m,n;
     try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0}
     try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0}
     m=Math.pow(10,Math.max(r1,r2));
     //last modify by deeka
     //动态控制精度长度
     n=(r1>=r2)?r1:r2;
     return ((arg1*m-arg2*m)/m).toFixed(n);
}

function computer(){
	if(document.all.flag.value == '1'){
		document.all.eab086.value = document.all.eab085.value;
	}else{
		//document.all.eab086.value = Subtr(accMul(document.all.eab084.value ,Subtr(accAdd(document.all.eab081.value,document.all.eab082.value),document.all.eab083.value)),document.all.eab085.value);
		var eab081=document.all.eab081.value;
		var eab082=document.all.eab082.value;
		var eab083=document.all.eab083.value;
		var eab084=document.all.eab084.value;
		var eab085=document.all.eab085.value;
		var eab086=((parseInt(eab081)+parseInt(eab082)-parseInt(eab083))*parseFloat(eab084)*0.995).toFixed(4)-eab085;
		document.all.eab086.value=eab086;
	}
	

}

function query(){}

function search(){
	var aae001=document.all.aae001.value;
	getInfo(aae001,getInfoSucc,null);
	
}

function getInfoSucc(response){
	document.all.eab081.value = response.data.eab081;
	document.all.eab082.value = response.data.eab082;
	document.all.eab083.value = response.data.eab083;
	document.all.eab084.value = response.data.eab084;
	document.all.eab085.value = response.data.eab085;
	document.all.eab086.value = response.data.eab086;
}

function save(){
	var aae001=document.all.aae001.value;
	var eab085=document.all.eab085.value;
	if(aae001.length>4){
		alert("年度长度不大于四位数");
		return;
	}
	odin.submit(document.cainfuinfusetForm,saveSuccess,null);
}


function saveSuccess(response){
	alert("保存成功");
	var aaz308=response.data;
	if(document.all.flag.value == '1'){
		odin.billPrint("JX01020045","","aaz308 "+aaz308,true);
	}else{
		odin.billPrint("JX01020042","","aaz308 "+aaz308,true);
	}
	
	
}

