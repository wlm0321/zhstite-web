var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}

//查询人员之后调用校验程序
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	document.all.flag.value="";
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}


function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	//alert(response.data.aac001);
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	
	
	document.all.aae006.value=response.data.aae006;
	document.all.aae012.value=response.data.hkc078;
	document.all.aae217.value=response.data.hkc079;
	
	odin.setSelectValue("aab301",response.data.aab301);
	getEab009();
	odin.setSelectValue("eab009",response.data.eab009);
	getEab030();
	odin.setSelectValue("eab030",response.data.eab030);
	
}




function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

/**
 * 根据低保申请类型来获取低保边缘户标准
 */
function changeHkc009Value(){
	var aac001=document.all.aac001.value;
	if(aac001==""){
		alert("请先选择人员！");
		odin.setSelectValue("hkc009","");
		return;
	}
	var hkc009 = document.all.hkc009.value;
	if(hkc009!=""){
		changeHkc009(hkc009,changeSucc,changeFail);
	}
}

function changeSucc(response){
	document.all.hkc098.value=response.data.hkc098;
	document.all.hkc182.value=response.data.hkc182;
	document.all.hkc183.value=response.data.hkc183;
	calHome();
}

function changeHkc013(){
	var hkc013=document.all.hkc013.value;
	if(hkc013!=null&&hkc013=="3"){//为混合家庭
		//document.getElementById("div_table").style.display="";
		document.getElementById("div_table2").style.display="";
		document.getElementById("hkc098SpanId").style.display="none";
		document.getElementsByName("hkc098")[0].style.display="none";
	}else{
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("hkc098SpanId").style.display="";
		document.getElementsByName("hkc098")[0].style.display="";
	}
	calHome();
}


function changeFail(response){
	odin.showErrorMessage(response);
}

//复选框值处理
function checkHKC020(){
	var hkc020_1=document.all.hkc020_1.checked;
	var hkc020_2=document.all.hkc020_2.checked;
	var hkc020_3=document.all.hkc020_3.checked;
	var hkc020_4=document.all.hkc020_4.checked;
	var hkc020_5=document.all.hkc020_5.checked;
	var hkc020="";
	if(hkc020_1){
		hkc020="1";
	}
	if(hkc020_2){
		hkc020=hkc020+"2";
	}
	if(hkc020_3){
		hkc020=hkc020+"3";
	}
	if(hkc020_4){
		hkc020=hkc020+"4";
	}
	if(hkc020_5){
		hkc020=hkc020+"5";
	}
	//alert(hkc020.length);
	document.all.hkc020.value=hkc020;
}

/**
 * 计算家庭收入合计
 */
function calHome(){
	var hkc038=document.all.hkc038.value;//粮食类
	var hkc039=document.all.hkc039.value;//蔬 菜 类
	var hkc040=document.all.hkc040.value;//林 果 类
	var hkc044=document.all.hkc044.value;//养猪、禽类
    var hkc042=document.all.hkc042.value;//水产养殖类
    var hkc046=document.all.hkc046.value;//其他养殖业
	var hkc041=document.all.hkc041.value;//其它类收入
	var hkc043=document.all.hkc043.value;//劳动力固定性收入
	var hkc045=document.all.hkc045.value;//劳动力临时收入
	var hkc047=document.all.hkc047.value;//经营性收入
	var hkc048=document.all.hkc048.value;//财产性收入
	var hkc049=document.all.hkc049.value;//转移性收入
	var hkc186=document.all.hkc186.value;//赡养、抚养、扶养收入
	var hkc093=0;
	if(hkc038!=null&&hkc038!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc038);
	}
	if(hkc039!=null&&hkc039!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc039);
	}
	if(hkc040!=null&&hkc040!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc040);
	}
	if(hkc044!=null&&hkc044!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc044);
	}
	if(hkc042!=null&&hkc042!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc042);
	}
	if(hkc046!=null&&hkc046!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc046);
	}
	if(hkc041!=null&&hkc041!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc041);
	}
	if(hkc043!=null&&hkc043!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc043);
	}
	if(hkc045!=null&&hkc045!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc045);
	}
	if(hkc047!=null&&hkc047!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc047);
	}
	if(hkc048!=null&&hkc048!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc048);
	}
	if(hkc049!=null&&hkc049!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc049);
	}
	if(hkc186!=null&&hkc186!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc186);
	}
	document.all.hkc093.value=hkc093;
	//alert(document.all.hkc176.value);
	if(document.all.hkc176.value!="0"){
		var hkc094=hkc093/parseInt(document.all.hkc176.value);
		document.all.hkc094.value=hkc094.toFixed(2);//年人均收入
		document.all.hkc095.value=(hkc094/parseInt(document.all.hkc090.value)).toFixed(2);//月人均收入
	}
	
	clcHKC096();
	
}

/**
 * 计算人员低保待遇
 */
function clcHKC096(){
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc176=document.all.hkc176.value;//享受待遇人数
	var hkc179=document.all.hkc179.value;//其中孤儿数
	var hkc180=document.all.hkc180.value;//其中城镇人数
	var hkc181=document.all.hkc181.value;//其中农村人数
	var hkc097=document.all.hkc097.value;//其中重度残疾人数
	var hkc098=document.all.hkc098.value;//低保标准
	var hkc095=document.all.hkc095.value;//低保月人均收入
	var hkc182=document.all.hkc182.value;//城镇低保标准
	var hkc183=document.all.hkc183.value;//农村低保标准
	var hkc179_c=document.all.hkc179_c.value;//城镇孤儿人数
	var hkc097_c=document.all.hkc097_c.value;//城镇重度残疾人数
	var hkc096=0;//家庭应发金额
	
	if(hkc009==null||hkc009==""){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc176==null||hkc176==""||hkc176=="0"){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc095==null||hkc095==""||hkc095=="0"){
		document.all.hkc096.value=0;
		return;
	}
	
	/**
	 * 低保待遇算法，（低保待遇标准-月人均收入）*（待遇享受人数-孤儿数-重度残疾人数）+孤儿数*60+重度参数人数*低保待遇标准
	 * 如果家庭户口选择为 混合家庭，则其中的低保标准参考人员的户口性质获取
	 */
	 //alert(hkc096);
	 if(hkc013!=null&&hkc013=="3"){//为混合家庭
	 	if(parseInt(hkc180)>0){//表示存在城镇人员
	 		hkc096=//(parseFloat(hkc182)-parseFloat(hkc095))*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
	 		        //+parseFloat(hkc179_c)*60+
	 		        parseFloat(hkc097_c)*parseFloat(hkc182);
	 	}
	 	if(parseInt(hkc181)>0){//表示存在农村人员
	 		hkc096=hkc096//+(parseFloat(hkc183)-parseFloat(hkc095))*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
	 		        //+(parseFloat(hkc179)-parseFloat(hkc179_c))*60+
	 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
	 	}
	 	
	 }else{
	 	hkc096=//(parseFloat(hkc098)-parseFloat(hkc095))*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
	 	       //+parseFloat(hkc179)*60+
	 	       parseFloat(hkc097)*parseFloat(hkc098);
	 }
	 if(hkc096<0){
	 	hkc096=0;
	 }
	 //alert(hkc096);
	 document.all.hkc096.value=hkc096.toFixed(2);
}

//点击保存调用事件
function save(){
	var hkc095=document.all.hkc095.value;
	var hkc098=document.all.hkc098.value;
	var bz=parseFloat(hkc098)*1.5;
	var hkc013=document.all.hkc013.value;
	if(hkc013!=null&&hkc013!='3'){
		if(parseFloat(hkc095)>parseFloat(bz)){
			alert("该申请家庭月人均收入大于"+bz+"(标准的150%)");
			return false;
		}
	}
	
	var benefitListStore=Ext.getCmp("gridItem").store;
 		var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
  			saveData[j]={};
  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  		saveData[j].hkc023=benefitListStore.data.itemAt(i).get('hkc023');
	  		saveData[j].aae144=benefitListStore.data.itemAt(i).get('aae144');
	  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  		saveData[j].age=benefitListStore.data.itemAt(i).get('age');
	  		saveData[j].aac006=benefitListStore.data.itemAt(i).get('aac006');
	  		saveData[j].aac004=benefitListStore.data.itemAt(i).get('aac004');
	  		saveData[j].hkc073=benefitListStore.data.itemAt(i).get('hkc073');
	  		saveData[j].hkc026=benefitListStore.data.itemAt(i).get('hkc026');
	  		saveData[j].hkc025=benefitListStore.data.itemAt(i).get('hkc025');
	  		saveData[j].hkc027=benefitListStore.data.itemAt(i).get('hkc027');
	  		saveData[j].hkc028=benefitListStore.data.itemAt(i).get('hkc028');
	  		saveData[j].hkc029=benefitListStore.data.itemAt(i).get('hkc029');
	  		saveData[j].aac011=benefitListStore.data.itemAt(i).get('aac011');
	  		saveData[j].hkc030=benefitListStore.data.itemAt(i).get('hkc030');
	  		saveData[j].hkc031=benefitListStore.data.itemAt(i).get('hkc031');
	  		saveData[j].aae044=benefitListStore.data.itemAt(i).get('aae044');
	  		saveData[j].hkc032=benefitListStore.data.itemAt(i).get('hkc032');
	  		saveData[j].hkc033=benefitListStore.data.itemAt(i).get('hkc033');
	  		saveData[j].eac149=benefitListStore.data.itemAt(i).get('eac149');
	  		saveData[j].hkc034=benefitListStore.data.itemAt(i).get('hkc034');
	  		saveData[j].hkc167=benefitListStore.data.itemAt(i).get('hkc167');
	  		saveData[j].hkc168=benefitListStore.data.itemAt(i).get('hkc168');
  			j++;	
 		}	
 		if(parseInt(j)<=0){
 			alert("不存在家庭成员信息！")
 			return false;
 		}
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.hkc2Data.value = gridJsonStr;
        //alert(document.all.hkc2Data.value.toString());
	 	odin.submit(OldEdgeInfoRegForm,saveSucc,saveFail);
}

function saveSucc(response){
	var flag=document.all.flag.value;
	if(flag=="modify"){
		alert("修改成功！");
	}else{
		alert("保存成功！");
	}
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function doReset(){
	odin.reset();
	return;
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in(102,104,106,107,203) ",true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}


/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   
   /**
    * 修改人员信息并计算其修改后可能变化的待遇
    */
   function aftereditgird(e){
   		change(e);
   		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c+1;
	    		}
	    		hkc097=hkc097+1;
	    	}
	    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c+1;
	    		}
	    		hkc179=hkc179+1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176+1;
	    		//alert(data.toString());
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181+1;
	    		}else{
	    			hkc180=hkc180+1;
	    		}
	    		
	    	}
	    }
	    document.all.hkc097.value=hkc097;
	    document.all.hkc097_n.value=parseInt(hkc097)-parseInt(hkc097_c);
	    document.all.hkc179.value=hkc179;
	    document.all.hkc180.value=hkc180;
	    document.all.hkc181.value=hkc181;
	    document.all.hkc176.value=hkc176;
	    document.all.hkc097_c.value=hkc097_c;
	    document.all.hkc179_c.value=hkc179_c;
	    //alert("1212");
	    calHome();
	    
   }
   
   
  function openEmpInfoCommonQuery(){
  	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择申请人！");
  		return;
  	}
  	var obj={};
  	obj.flag="add";
  	obj.aac001=aac001;
  	
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/inforeg/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001")==rs.aac001){
	    		alert("该人员已经在存在！");
	    		return;
	    	}
	    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c+1;
	    		}
	    		hkc097=hkc097+1;
	    	}
	    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c+1;
	    		}
	    		hkc179=hkc179+1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176+1;
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181+1;
	    		}else{
	    			hkc180=hkc180+1;
	    		}
	    		
	    	}
		}    
		var aac006_1=rs.aac006;
		odin.addGridRowData('gridItem',{aaa:'<a href=javascript:doDelete('+rs.aac001+');>删除</a>',aac001:rs.aac001,hkc023:rs.hkc023,aae144:rs.hkc072,aac003:rs.aac003,
		         aae135:rs.aae135,age:rs.age,aac006:aac006_1,aac004:rs.aac004,hkc073:rs.hkc073,hkc026:rs.hkc026,
		         hkc025:rs.hkc025,hkc027:rs.hkc027,hkc028:rs.hkc028,hkc167:rs.hkc167,hkc168:rs.hkc168,hkc029:rs.hkc029,aac011:rs.aac011,hkc030:rs.hkc030,
		         hkc031:rs.hkc031,aae044:rs.aae044,hkc032:rs.hkc032 ,hkc033:rs.hkc033,eac149:rs.eac149,hkc034:rs.hkc034});
		document.all.hkc014.value=count+1;
		if(rs.hkc028!=null&&rs.hkc028=="6"){
			if(rs.hkc073=="2"){
				document.all.hkc097_c.value=hkc097_c+1;
    		}
			document.all.hkc097.value=hkc097+1;
		}
		if(rs.hkc029=="13"){//判断是否为孤儿
    		document.all.hkc179.value=hkc179+1;
    		if(rs.hkc073=="2"){
				document.all.hkc179_c.value=hkc179_c+1;
    		}
	    }
    	if(rs.hkc023=="1"){//为家庭人员
    		document.all.hkc176.value=hkc176+1;
    		if(rs.hkc073=="1"){//为农村人员
    			document.all.hkc181.value=hkc181+1;
    		}else{
    			document.all.hkc180.value=hkc180+1;
    		}
    		
    	}
    	document.all.hkc097_n.value=parseInt(document.all.hkc097.value)-parseInt(document.all.hkc097_c.value);
		changeHkc018();
		calHome();
	}
	
}

function doModify(){
	alert("修改");
}
	
//删除家庭成员信息
function doDelete(aac001){
	if(confirm("确定删除该人员信息！")){
		doDelete1(aac001);
	}
	return;
}

/**
 * 根据传入的人员内码删除其信息
 */
function doDelete1(aac001){
	var grid=Ext.getCmp('gridItem').store;
    var data=grid.data;
    var count = data.length;
    var hkc097=document.all.hkc097.value;
    var hkc179=document.all.hkc179.value;
    var hkc180=document.all.hkc180.value;
    var hkc181=document.all.hkc181.value;
    var hkc176=document.all.hkc176.value;
    var hkc179_c=document.all.hkc179_c.value;
    var hkc097_c=document.all.hkc097_c.value;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
    		if(data.itemAt(i).get("hkc028")=="6"){
    			//alert(hkc097);
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c-1;
	    		}
    			hkc097=hkc097-1;
    		}
    		if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c-1;
	    		}
	    		hkc179=hkc179-1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176-1;
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181-1;
	    		}else{
	    			hkc180=hkc180-1;
	    		}
	    		
	    	}
	    	count=count-1;
    		grid.remove(data.itemAt(i));
    	}
	}
	//alert(hkc097);
	document.all.hkc014.value=count;
	document.all.hkc097.value=hkc097;  
	document.all.hkc179.value=hkc179;
	document.all.hkc180.value=hkc180;
	document.all.hkc181.value=hkc181;
	document.all.hkc176.value=hkc176;
	document.all.hkc179_c.value=hkc179_c;
	document.all.hkc097_c.value=hkc097_c;
	document.all.hkc097_n.value=parseInt(document.all.hkc097.value)-parseInt(document.all.hkc097_c.value);
	changeHkc018();
	calHome();  
	//alert("删除");
}


function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014).toFixed(2);;
		}
		
	}
	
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

function change(e){
    var grid = e.grid;
    //var record = e.record;
    var field = e.field;
    //var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
   	// var column = e.column;
    //var cancel = e.cancel;
  	var sel_data;
	if (odin.cueSelectArrayData.length > 0) {
		eval("window." + field + "_select = odin.cueSelectArrayData; ");
	}
    if(eval("window."+field+"_select")){
        sel_data  = eval(field+"_select");
        for(i=0;i<sel_data.length;i++){
            if(sel_data[i][1] == value){
                grid.store.getAt(row).set(field,sel_data[i][0]);
            }
        }
    }
    var rowData = grid.store.getAt(row);
}

