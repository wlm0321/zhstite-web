function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	var obj=window.dialogArguments;
	if(obj.flag=="modify"){
		checkModifyPerson(aac001,checkPersonSucc,checkPersonFail);
	}else{
	//alert(aac001);
		checkPerson(aac001,checkPersonSucc,checkPersonFail);
	}
}

function changgeHkc033(){
	var eac001=document.all.eac001.value;
	if(eac001==null||eac001==""){
		odin.setSelectValue("hkc033","");
		alert("请先选择人员！");
		return false;
	}
	//alert(eac001);
	var hkc033=document.all.hkc033.value;
	if(hkc033!=null&&(hkc033=="6"||hkc033=="7")){
		document.all.eac149.value="";
	}else{
		document.all.eac149.value=eac001;
	}
	
}

function changeHKC028(){
	var hkc028=document.all.hkc028.value;
	if(hkc028!=null&&hkc028!=""){
		if(hkc028=="4"){//残疾有证 则等级中显示3级以下的包括
			odin.loadDataForSelectStore('hkc168','HKC168',"2",null,true);
			document.getElementById("div_table").style.display="";
		}else if(hkc028=="6"){//重度残疾则显示 2级以上的包括
			odin.loadDataForSelectStore('hkc168','HKC168',"1",null,true);
			document.getElementById("div_table").style.display="";
		} else if(hkc028=="7"){
			odin.loadDataForSelectStore('hkc168','HKC168',null,null,true);
			document.getElementById("div_table").style.display="";
		}else{
			document.all.hkc167.value="";
			odin.setSelectValue("hkc168","");
			document.getElementById("div_table").style.display="none";
		}
	}else{
		document.all.hkc167.value="";
		odin.setSelectValue("hkc168","");
		document.getElementById("div_table").style.display="none";
	}
}

function save(){
	//alert(document.all.hkc023.value);
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==""){
		alert("请先选择人员！");
		return;
	}
	var medDTO={};
		medDTO.aac001=document.all.aac001.value;
		medDTO.aac003=document.all.aac003.value;
		medDTO.aac004=document.all.aac004.value;
		medDTO.aae135=document.all.aae135.value;
		var aac006=document.all.aac006.value;
		medDTO.aac006=aac006;
		medDTO.age=document.all.age.value;
		medDTO.hkc073=document.all.hkc073.value;
		medDTO.hkc026=document.all.hkc026.value;
		medDTO.hkc025=document.all.hkc025.value;
		medDTO.hkc027=document.all.hkc027.value;
		medDTO.hkc028=document.all.hkc028.value;
		medDTO.hkc029=document.all.hkc029.value;
		medDTO.aac011=document.all.aac011.value;
		medDTO.hkc030=document.all.hkc030.value;
		medDTO.hkc031=document.all.hkc031.value;
		medDTO.aae044=document.all.aae044.value;
		medDTO.hkc032=document.all.hkc032.value;
		medDTO.hkc033=document.all.hkc033.value;
		medDTO.eac149=document.all.eac149.value;
		medDTO.hkc034=document.all.hkc034.value;
	    medDTO.hkc023=document.all.hkc023.value;
	    medDTO.hkc072=document.all.hkc072.value;
	    medDTO.hkc167=document.all.hkc167.value;
	    medDTO.hkc168=document.all.hkc168.value;
	    
	if(!checkSave(medDTO)){
		return;
	}
	    
	window.returnValue=medDTO;
	window.close();
}

/**
 * 保存前校验
 */
function checkSave(medDTO){
	
	if(medDTO.hkc023==null||medDTO.hkc023==""){
		alert("请先选择【与申请家庭关系】！");
		return false;
	}
	if(medDTO.hkc072==null||medDTO.hkc072==""){
		alert("请先选择【与户主关系】！");
		return;
	}
	if(medDTO.aac006==null||medDTO.aac006==""){
		alert("请先填写【出生日期】！");
		return;
	}
	if(medDTO.hkc073==null||medDTO.hkc073==""){
		alert("请先选择【户口性质】！");
		return false;
	}
	if(medDTO.hkc025==null||medDTO.hkc025==""){
		alert("请先选择【职业状态】！");
		return false;
	}
	if(medDTO.hkc027==null||medDTO.hkc027==""){
		alert("请先选择【婚姻状态】！");
		return false;
	}
	if(medDTO.hkc028==null||medDTO.hkc028==""){
		alert("请先选择【健康状态】！");
		return false;
	}else if(medDTO.hkc028=="4"||medDTO.hkc028=="6"){
		if(medDTO.hkc167==null||medDTO.hkc167==""){
			alert("请先选择【残疾证号】！");
			return false;
		}
		if(medDTO.hkc168==null||medDTO.hkc168==""){
			alert("请先选择【残疾等级】！");
			return false;
		}
	}
	if(medDTO.hkc029==null||medDTO.hkc029==""){
		alert("请先选择【特殊类别】！");
		return false;
	}
	if(medDTO.aac011==null||medDTO.aac011==""){
		alert("请先选择【文化程度】！");
		return false;
	}
	if(medDTO.hkc030==null||medDTO.hkc030==""){
		alert("请先选择【政治面貌】！");
		return false;
	}
	if(medDTO.hkc031==null||medDTO.hkc031==""){
		alert("请先输入【月收入】！");
		return false;
	}
	if(medDTO.hkc034==null||medDTO.hkc034==""){
		alert("请先输入【是否享受医保】！");
		return false;
	}
	if(medDTO.hkc033==null||medDTO.hkc033==""){
		alert("请先输入【医保类型】！");
		return false;
	}
	if(medDTO.hkc033!="7"&&(medDTO.eac149==null||medDTO.eac149=="")){
		alert("请先输入【医保卡号】！");
		return false;
	}
	return true;
}

function doReset(){
	odin.reset();
}



//查询家庭成员基本信息，并向页面赋值
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	var obj=window.dialogArguments;
	if(obj.aac001==response.data.aac001){//判断是否和申请人一致，是则于本人关系赋值“本人”
		odin.setSelectValue("hkc072","8");
	}
	
	
	
	document.all.aac001.value=response.data.aac001;
	document.all.eac001.value=response.data.eac001;
	document.all.aac003.value=response.data.aac003;
	document.all.aae135.value=response.data.aae135;
	
	var aac011=response.data.aac011;
	var hkc027=response.data.aac017;
	
	odin.setSelectValue("aac004",response.data.aac004);
	odin.setSelectValue("hkc023","1");//默认人员信息类别为“家庭成员”
	//alert(aac011);
	if(aac011!=null&&aac011.trim()!=""){
		odin.setSelectValue("aac011",aac011);
	}
	
	if(hkc027!=null&&hkc027.trim()!=""){
		odin.setSelectValue("hkc027",hkc027);
	}
	
	var aac0061=response.data.aac006.toString();
	
	document.all.aac006.value=aac0061.substring(0,4)+"-"+aac0061.substring(4,6)+"-"+aac0061.substring(6,8);
	calcAge();
	
	odin.setSelectValue("hkc034",response.data.hkc034);
	odin.setSelectValue("hkc033",response.data.hkc033);
	document.all.eac149.value=response.data.eac149;
	//odin.setSelectValue("eab009",response.data.eab009);
	//odin.setSelectValue("eab030",response.data.eab030);
}


//计算其年龄，计算到 日
function calcAge(){
	doTime(document.all.aac006);
	var brith=document.all.aac006.value;
	var age;
	var aDate=new Date();
	var thisYear=aDate.getYear();
	var thisMonth=aDate.getMonth()+1;
	var thisDay=aDate.getDate();
	brith=brith.replace('-','');
	brithy=brith.substr(0,4);
	brithm=brith.substr(4,2);
	brithd=brith.substr(6,2);
	//alert(thisMonth);
	//alert(brithm);
	if(thisYear-brithy<0)
	{
	       alert("输入错误!");
	       age="";
	}else{
       if(thisMonth-brithm<0)//判断月份，如果出生的月份大于现在月份，则减一岁
       {
            age = thisYear-brithy-1;
       }else if(thisMonth-brithm==0){//月份相同则判断其日
       		if(thisDay-brithd>0){//出生日为当前日期之后的则减一岁
       			age=thisYear-brithy-1;
       		}else{
       			age=thisYear-brithy;
       		}
       }else{//出生月份小于当前月份的 则不判断日
            age = thisYear-brithy;
       }
	}
    document.all.age.value=age;   
	
}
function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
}

//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function changeReadOnly(){
	var hkc025=document.all.hkc025.value;
//	if(hkc025=='0'){
//		document.all.hkc031.value="0";
//		Ext.getCmp("hkc031").getEl().dom.readOnly = true;
//	}else{
//		Ext.getCmp("hkc031").getEl().dom.readOnly = false;
//		document.all.hkc031.value="";
//	}
}

