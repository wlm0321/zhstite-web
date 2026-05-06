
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
	    var hkc184=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
//	    var
	    var hkc097_c=0;
	    var hkc179_c=0;
	    var hkc184_c=0;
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
	    	if(data.itemAt(i).get("hkc029")=="14"){//判断是否为事实无人抚养
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc184_c=hkc184_c+1;
	    		}
	    		hkc184=hkc184+1;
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
	    if(rs.hkc029=="14"){//判断是否为事实无人抚养
    		document.all.hkc184.value=hkc184+1;
    		if(rs.hkc073=="2"){
				document.all.hkc184_c.value=hkc184_c+1;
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
		changeHkc018();
		calHome();
	}
	
}

function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014);
		}
	}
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
    var delnum=null;
//    var hkc097=document.all.hkc097.value;
//    var hkc179=document.all.hkc179.value;
//    var hkc180=document.all.hkc180.value;
//    var hkc181=document.all.hkc181.value;
//    var hkc176=document.all.hkc176.value;
//    var hkc179_c=document.all.hkc179_c.value;
//    var hkc097_c=document.all.hkc097_c.value;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
//    		if(data.itemAt(i).get("hkc028")=="6"){
//    			//alert(hkc097);
//    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
//	    			hkc097_c=hkc097_c-1;
//	    		}
//    			hkc097=hkc097-1;
//    		}
//    		if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
//    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
//	    			hkc179_c=hkc179_c-1;
//	    		}
//	    		hkc179=hkc179-1;
//	    	}
//	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
//	    		hkc176=hkc176-1;
//	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
//	    			hkc181=hkc181-1;
//	    		}else{
//	    			hkc180=hkc180-1;
//	    		}
//	    		
//	    	}
//	    	count=count-1;
    		delnum=i;
    	}
	}
	grid.remove(data.itemAt(delnum));
	//alert(hkc097);
//	document.all.hkc014.value=count;
//	document.all.hkc097.value=hkc097;  
//	document.all.hkc179.value=hkc179;
//	document.all.hkc180.value=hkc180;
//	document.all.hkc181.value=hkc181;
//	document.all.hkc176.value=hkc176;
//	document.all.hkc179_c.value=hkc179_c;
//	document.all.hkc097_c.value=hkc097_c;
	changeHkc018();
	calHome();  
	//alert("删除");
	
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
	    var hkc184=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0;
	    var hkc179_c=0;
	    var hkc184_c=0;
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
	    	if(data.itemAt(i).get("hkc029")=="14"){//判断是否为事实无人抚养
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc184_c=hkc184_c+1;
	    		}
	    		hkc184=hkc184+1;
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
	    document.all.hkc179.value=hkc179;
	    document.all.hkc184.value=hkc184;
	    document.all.hkc180.value=hkc180;
	    document.all.hkc181.value=hkc181;
	    document.all.hkc176.value=hkc176;
	    document.all.hkc097_c.value=hkc097_c;
	    document.all.hkc179_c.value=hkc179_c;
	    document.all.hkc184_c.value=hkc184_c;
	    //alert("1212");
	    calHome();
   }
   
 

/**
 * 计算家庭收入合计
 */
function calHome(){
	var benefitListStore=Ext.getCmp("gridItem").store;
	var sumHkc014 = 0;
	var sumHkc043 = 0;  
	var sumHkc176 = 0;
	var sumHkc097 = 0;
	var sumHkc179 = 0;
	var sumHkc184 = 0;
	var sumHkc180 = 0;
	var sumHkc181 = 0;
	var sumHkc097_c = 0;
	var sumHkc179_c = 0;
	var sumHkc184_c = 0;
	//alert(benefitListStore.data.length);
	for(var i=0;i<benefitListStore.data.length;i++){
  		sumHkc043=(sumHkc043+parseFloat(benefitListStore.data.itemAt(i).get('hkc031'))*parseInt(document.all.hkc090.value));
  		sumHkc014++;
  		var hkc073=benefitListStore.data.itemAt(i).get('hkc073');
  		var hkc023=benefitListStore.data.itemAt(i).get('hkc023');
  		if(hkc023=="1"){
  			if(hkc073=="1"){//为农村人员
    			sumHkc181=sumHkc181+1;
    		}else{
    			sumHkc180=sumHkc180+1;
    		}
  			sumHkc176++;
  		}
  		var hkc028=benefitListStore.data.itemAt(i).get('hkc028');
  		if(hkc028=="6"||hkc028=="重度残疾"){
  			if(hkc073=="2"){//为城镇人员
    			sumHkc097_c=sumHkc097_c+1;
    		}
  			sumHkc097++;
  		}
  		var hkc029=benefitListStore.data.itemAt(i).get('hkc029');
  		if(hkc029=="13"){
  			if(hkc073=="2"){//为城镇人员
    			sumHkc179_c=sumHkc179_c+1;
    		}
  			sumHkc179++;
  		}
  		if(hkc029=="14"){
  			if(hkc073=="2"){//为城镇人员
    			sumHkc184_c=sumHkc184_c+1;
    		}
  			sumHkc184++;
  		}
	}
	document.all.hkc014.value=sumHkc014;
	document.all.hkc043.value=sumHkc043;
	document.all.hkc176.value=sumHkc176;
	document.all.hkc097.value=sumHkc097;
	document.all.hkc179.value=sumHkc179;
	document.all.hkc184.value=sumHkc184;
	document.all.hkc180.value=sumHkc180;
	document.all.hkc181.value=sumHkc181;
	document.all.hkc097_c.value=sumHkc097_c;
	document.all.hkc179_c.value=sumHkc179_c;
	document.all.hkc184_c.value=sumHkc184_c;
	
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
	var hkc186=document.all.hkc186.value;//赡养费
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
		document.all.hkc094.value=hkc094.toFixed(2); //年人均收入
		var hkc095=(hkc094/parseInt(document.all.hkc090.value));
		document.all.hkc095.value=hkc095.toFixed(2); //月人均收入
	}
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014);
		}
	}
	clcHKC096All();
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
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

//增加房产信息
function openEmpInfoHouseQuery(){
  	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择申请人！");
  		return;
  	}
  	var obj={};
  	obj.flag="add";
  	
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/checkapply/HouseInfo.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:22");
	if(rs){
		odin.addGridRowData('gridItem2',{aaa:'<a href=javascript:Delete2();>删除</a>',hkc331:rs.hkc331,hkc332:rs.hkc332,aae019:rs.aae019,hkc307:rs.hkc307,hkc308:rs.hkc308,hkc058:rs.hkc058});
	}
}

//删除房产信息
function Delete2(){
	
	//var sm = new Ext.grid.CheckboxSelectionModel({singleSelection:true});
	//var sm=new Ext.grid.RowSelectionModel({ singleSelect: true });
	var grid=Ext.getCmp("gridItem2");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	grid.store.remove(record);
}


//增加车辆信息
function openEmpInfoCarQuery(){
  	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择申请人！");
  		return;
  	}
  	var obj={};
  	obj.flag="add";
  	
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/checkapply/CarInfo.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:22");
	if(rs){
		odin.addGridRowData('gridItem3',{aaa:'<a href=javascript:Delete3();>删除</a>',hkc333:rs.hkc333,hkc334:rs.hkc334,aae019:rs.aae019,hkc060:rs.hkc060,hkc061:rs.hkc061,hkc062:rs.hkc062});
	}
}

//删除房产信息
function Delete3(){
	var grid=Ext.getCmp("gridItem3");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	grid.store.remove(record);
}

 function aftereditgird2(e){
   		change(e);
 }
  function aftereditgird3(e){
   		change(e);
 }
 
 function changeReadOnly(response){
	var hkc142 = document.all.hkc142.value;
	var aac001 = document.all.aac001.value;
	
	if(hkc142=='1'||hkc142=='2'||hkc142=='8'){
		document.getElementById('civil_applyinfo').style.display = "";
		document.getElementById('civil_payinfo').style.display = "";
		if(hkc142=='1'){
			odin.loadDataForSelectStore('hkc009','HKC009',"1",null,true);
			odin.setSelectValue("hkc009","");
			odin.setComboReadOnly("hkc010",false);
			odin.setComboReadOnly("hkc012",false);
		}
		if(hkc142=='8'){
			odin.loadDataForSelectStore('hkc009','HKC009',"3",null,true);
			odin.setSelectValue("hkc009","");
			odin.setComboReadOnly("hkc010",true);
			odin.setComboReadOnly("hkc012",true);
		}
		if(hkc142=='2'){		
			odin.loadDataForSelectStore('hkc009','HKC009',"2",null,true);
			odin.setSelectValue("hkc009","");
			odin.setSelectValue("hkc010","");
			odin.setSelectValue("hkc012","");
			odin.setComboReadOnly("hkc010",true);
			odin.setComboReadOnly("hkc012",true);
		}
	}else if(hkc142=='4'){
		document.getElementById('civil_payinfo').style.display = "";
		document.getElementById('civil_applyinfo').style.display = "none";
    }else if(hkc142=='5'){
    	var sql = "select aac001 from hkc2 where hkc033 = '9' and (hkc305 = '1' or hkc305 is null) and aac001 = "+aac001;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount>='1'){
			document.getElementById('grid5_s').style.display = "";
			document.getElementById('grid5').style.display = "";
			document.getElementById('civil_payinfo').style.display = "";
			document.getElementById('civil_applyinfo').style.display = "none";
		}else{
			document.getElementById('grid4_s').style.display = "";
			document.getElementById('grid4').style.display = "";
			document.getElementById('civil_payinfo').style.display = "";
			document.getElementById('civil_applyinfo').style.display = "none";
//			document.all.hkc200.value=response.data.hkc200;
//			odin.setSelectValue("aae008",response.data.aae008);
//			document.all.aae010.value=response.data.aae010;
//			document.all.hkc301.value=response.data.hkc301;
		}
		
    }else if(hkc142=='10'){
    	var sql = "select aac001 from hkm2 where aae100 = '1' and aae016 = '1' and aac001 = "+aac001;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount>='1'){
			document.getElementById('grid5_s').style.display = "";
			document.getElementById('grid5').style.display = "";
			document.getElementById('civil_payinfo').style.display = "";
			document.getElementById('civil_applyinfo').style.display = "none";
		}else{
			document.getElementById('grid4_s').style.display = "";
			document.getElementById('grid4').style.display = "";
			document.getElementById('civil_payinfo').style.display = "";
			document.getElementById('civil_applyinfo').style.display = "none";
//			document.all.hkc200.value=response.data.hkc200;
//			odin.setSelectValue("aae008",response.data.aae008);
//			document.all.aae010.value=response.data.aae010;
//			document.all.hkc301.value=response.data.hkc301;
		}
		
    }
	if(hkc142=='3'){
		document.getElementById('civil_applyinfo').style.display = "none";
		document.getElementById('civil_payinfo').style.display = "none";
		document.all.hkc038.value="";
		document.all.hkc039.value="";
		document.all.hkc040.value="";
		document.all.hkc044.value="";
		document.all.hkc042.value="";
		document.all.hkc046.value="";
		document.all.hkc186.value="";
		Ext.getCmp("hkc038").getEl().dom.readOnly = true;
		Ext.getCmp("hkc039").getEl().dom.readOnly = true;
		Ext.getCmp("hkc040").getEl().dom.readOnly = true;
		Ext.getCmp("hkc044").getEl().dom.readOnly = true;
		Ext.getCmp("hkc042").getEl().dom.readOnly = true;
		Ext.getCmp("hkc046").getEl().dom.readOnly = true;
		Ext.getCmp("hkc186").getEl().dom.readOnly = true;
	}else{
		Ext.getCmp("hkc038").getEl().dom.readOnly = false;
		Ext.getCmp("hkc039").getEl().dom.readOnly = false;
		Ext.getCmp("hkc040").getEl().dom.readOnly = false;
		Ext.getCmp("hkc044").getEl().dom.readOnly = false;
		Ext.getCmp("hkc042").getEl().dom.readOnly = false;
		Ext.getCmp("hkc046").getEl().dom.readOnly = false;
		Ext.getCmp("hkc186").getEl().dom.readOnly = false;
	}
	calHome();
}

function clcHKC096All(){
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc142=document.all.hkc142.value;//核对类别
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc176=document.all.hkc176.value;//享受待遇人数
	var hkc179=document.all.hkc179.value;//其中孤儿数
	var hkc184=document.all.hkc184.value;//其中事实无人抚养人数
	var hkc180=document.all.hkc180.value;//其中城镇人数
	var hkc181=document.all.hkc181.value;//其中农村人数
	var hkc097=document.all.hkc097.value;//其中重度残疾人数
	var hkc098=document.all.hkc098.value;//低保标准
	var hkc095=document.all.hkc095.value;//低保月人均收入
	var hkc505=document.all.hkc505.value;//低保月人均支出
	var hkc182=document.all.hkc182.value;//城镇低保标准
	var hkc183=document.all.hkc183.value;//农村低保标准
	var hkc179_c=document.all.hkc179_c.value;//城镇孤儿人数
	var hkc184_c=document.all.hkc184_c.value;//城镇事实无人抚养人数
	var hkc097_c=document.all.hkc097_c.value;//城镇重度残疾人数
	var hkc009=document.all.hkc009.value;//申请类别
	var bcje=0;//补差金额
	var hkc096=0;//家庭应发金额
	
	if(hkc009==null||hkc009==""){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc176==null||hkc176==""||hkc176=="0"){
		document.all.hkc096.value=0;
		return;
	}
//	if(hkc095==null||hkc095==""||hkc095=="0"){
//		document.all.hkc096.value=0;
//		return;
//	}
	
	if(hkc009==null||hkc009=="3"||hkc009=="4"){//为边缘户申请。。。没有补足到60
		/**
		 * 低保待遇算法，（低保待遇标准-月人均收入）*（待遇享受人数-孤儿数-重度残疾人数）+孤儿数*60+重度参数人数*低保待遇标准
		 * 如果家庭户口选择为 混合家庭，则其中的低保标准参考人员的户口性质获取
		 */
		 if(hkc013!=null&&hkc013=="3"){//为混合家庭
		 	if(parseInt(hkc180)>0){//表示存在城镇人员
		 		hkc096=//(parseFloat(hkc182)-parseFloat(hkc095))*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
		 		       // +parseFloat(hkc179_c)*60
		 		        parseFloat(hkc097_c)*parseFloat(hkc182);
		 	}
		 	if(parseInt(hkc181)>0){//表示存在农村人员
		 		hkc096=hkc096//+(parseFloat(hkc183)-parseFloat(hkc095))*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
		 		        //+(parseFloat(hkc179)-parseFloat(hkc179_c))*60
		 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
		 	}
		 	
		 }else{
		 	
		 	hkc096=//(parseFloat(hkc098)-parseFloat(hkc095))*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
		 	      // +parseFloat(hkc179)*60+
		 	       parseFloat(hkc097)*parseFloat(hkc098);
		 }
	}else{//为低保申请 需要有补足算法 
	     if(hkc013!=null&&hkc013=="3"){//为混合家庭
	 	        if(parseInt(hkc180)>0){//表示存在城镇人员
		 		bcje=parseFloat(hkc182)-parseFloat(hkc095);//获取城镇补差金额
		 		if(bcje<60){//补差金额不到60的补足到60
		 			bcje=60;
		 		}
		 		hkc096=bcje*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc184_c))
		 		        +parseFloat(hkc179_c)*60+parseFloat(hkc184_c)*60;
	 	        }
			 	if(parseInt(hkc181)>0){//表示存在农村人员
			 		bcje=parseFloat(hkc183)-parseFloat(hkc095);//获取农村补差金额
			 		if(bcje<60){//补差金额不到60的补足到60
			 			bcje=60;
			 		}
			 		hkc096=hkc096+bcje*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)
			 				-parseFloat(hkc184)+parseFloat(hkc184_c))
			 		        +(parseFloat(hkc179)-parseFloat(hkc179_c))*60+(parseFloat(hkc184)-parseFloat(hkc184_c))*60;
			 	}
		 }else{//正常计算
		 	bcje=parseFloat(hkc098)-parseFloat(hkc095);//获取补差金额
	 		if(bcje<60){//补差金额不到60的补足到60
	 			bcje=60;
	 		}
		 	hkc096=bcje*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc184))
		 	       +parseFloat(hkc179)*60+parseFloat(hkc184)*60;
		 }
	 }
	
	
	 if(hkc096<0){
	 	hkc096=0;
	 }
	 if(hkc142=='8'){
	 	var jsr =parseFloat(hkc095)-parseFloat(hkc505);
	 	if(hkc098!=null&&hkc098!=""){
			if(jsr<=0){
				jsr=0;
			}
			var a = parseFloat(hkc098)-parseFloat(jsr);
			if(a<=0){
				a=0;
			}
			if(0<a&&a<=60){
				a=60;
			}
			hkc096 = a*hkc176;
	 	}
	 }
	 document.all.hkc096.value=Math.ceil(hkc096.toFixed(2));
}

