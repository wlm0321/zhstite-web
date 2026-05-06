 function openOutMedOrgMgmtQuery1 (){
 	var obj={}
 	obj.f=1;
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/outmedorgmgmt/outmedorgmgmt.jsp?",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:40");	
	if(rs){
		var aae044 =rs.aae044.replace("~~","").split("~");
		if(aae044[0]==''){
	 		return;
	 	} 
	 	var aaz107 =rs.aaz107.replace("~~","").split("~");
	 	var akb022 =rs.akb022.replace("~~","").split("~");
		if(aae044.length!=aaz107.length){
			alert("数据异常");
		}
	 	for (var k=0;k<aae044.length;k++){
		 	if(document.all.akb021_1.value==''){
		 		 document.all.akb021_1.value=aae044[k] ;
			     document.all.akb0201.value =aaz107[k];	
			     odin.setSelectValue("akb022_1",akb022[k]);
			     continue;
		 	}
		 	if(document.all.akb021_2.value==''){
		 		 document.all.akb021_2.value=aae044[k] ;
			     document.all.akb0202.value =aaz107[k];	
			     odin.setSelectValue("akb022_2",akb022[k]);
			     continue;
		 	}
		 	if(document.all.akb021_3.value==''){
			 	document.all.akb021_3.value = aae044[k] ;
				document.all.akb0203.value  = aaz107[k];	
				odin.setSelectValue("akb022_3",akb022[k]);
			    continue;
		 	}
		 	if(document.all.akb021_4.value==''){
		 		document.all.akb021_4.value = aae044[k] ;
		    	document.all.akb0204.value  = aaz107[k];	
			    odin.setSelectValue("akb022_4",akb022[k]);
			    continue;
		 	}
	 	}
	}
 }

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	  document.all.aac001.value=aac001;
	  document.all.eac001.value=response.eac001;
	  document.all.aac003.value=response.aac003;
	  document.all.aae135.value=response.aae135;
	  
	  odin.setSelectValue("nd","");
	  document.all.zy.value = "";
	  document.all.bndzy.value = "";
	 if(document.all.mode.value=='1'){
	checkMsgInfo(aac001,isTheBodySuccess,null);}
	if(document.all.mode.value=='2'){
		setgrid1();
	}
}
function isTheBodySuccess(response){
	
 if((response.data.flag == "-1")){
      if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  } 
  
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.kc81List.length); 
	for(var i=0;i<response.data.kc81List.length;i++){		
		gridData[i]=new Ext.data.Record({});
	     gridData[i].data.ekc207=(response.data.kc81List[i])[0];
         gridData[i].data.aac001=(response.data.kc81List[i])[1];
  	     gridData[i].data.ake021=(response.data.kc81List[i])[2];;//赋给aaz267
		 gridData[i].data.ake024=(response.data.kc81List[i])[3];
		 gridData[i].data.ekc208=(response.data.kc81List[i])[4];
		 
		 var aae041=(response.data.kc81List[i])[5];
		 
		 var aae042=(response.data.kc81List[i])[6];
		 var aae030=(response.data.kc81List[i])[7];
		 
		 var aae031=(response.data.kc81List[i])[8];
		 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2); 
		 if(aae031 != null && aae031 != ""){
         	var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2); 		 	
		 }else{
		 	var b= '9999'+"-"+'99'+"-"+'99';
		 }   
		 var c= aae041.toString().substr(0,4)+"-"+aae041.toString().substr(4,2)+"-"+aae041.toString().substr(6,2);
		 if(aae042 != null && aae042 != ""){
         	var d= aae042.toString().substr(0,4)+"-"+aae042.toString().substr(4,2)+"-"+aae042.toString().substr(6,2); 		 	
		 }else{
		 	var d= '9999'+"-"+'99'+"-"+'99';
		 } 
		gridData[i].data.aae041=c;
		gridData[i].data.aae042= d;
		gridData[i].data.aae030=a;
		gridData[i].data.aae031= b;
		gridData[i].data.ake001=(response.data.kc81List[i])[9] ;
		gridData[i].data.ekc209=(response.data.kc81List[i])[10] ;
		gridData[i].data.ekc210=(response.data.kc81List[i])[11] ;
		gridData[i].data.ekc211=(response.data.kc81List[i])[12] ;
		//gridData[i].data.aaz107=(response.data.kc81List[i])[13] ;
		//gridData[i].data.aae044=(response.data.kc81List[i])[14] ;

	
	 
		}
		
	 
	gridStore.removeAll();
	gridStore.add(gridData);

}
function getInfo(record,index){

	odin.setSelectValue("aae044",record.get('value'))
	document.all.aaz107.value=record.get('key');
		}
		function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aaz286.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		document.all.akb0201.value=rs.akb020;	
	}	
}
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		
  		document.all.ekc207.value=ds.itemAt(rowIndex).get("ekc207");
		document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
		if(ds.itemAt(rowIndex).get("ake021")!=null){
		document.all.ake021.value=ds.itemAt(rowIndex).get("ake021");	
		}	
		if(ds.itemAt(rowIndex).get("ake024")!=null){	
		document.all.ake024.value=ds.itemAt(rowIndex).get("ake024");
		}
		if(ds.itemAt(rowIndex).get("ekc208")!=null){	
		document.all.ekc208.value=ds.itemAt(rowIndex).get("ekc208");
		}
        document.all.aae041.value= ds.itemAt(rowIndex).get("aae041");
	   document.all.aae042.value=ds.itemAt(rowIndex).get("aae042");
	   document.all.aae030.value= ds.itemAt(rowIndex).get("aae030");
	   document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	   odin.setSelectValue("ake001",ds.itemAt(rowIndex).get("ake001"));
	   if(ds.itemAt(rowIndex).get("ekc209")!=null){	
	   document.all.ekc209.value=ds.itemAt(rowIndex).get("ekc209");
	   }
	   if(ds.itemAt(rowIndex).get("ekc210")!=null){	
	   document.all.ekc210.value=ds.itemAt(rowIndex).get("ekc210");
	   }
	   if(ds.itemAt(rowIndex).get("ekc211")!=null){	
	   document.all.ekc211.value=ds.itemAt(rowIndex).get("ekc211");
	   }	       
       getHospital(document.all.ekc207.value,getHospitalSuccess,getHospitalFail);
       document.all.numid.value=ds.itemAt(rowIndex).get("numid");
	}
	
	function getHospitalSuccess(response){
			
			document.all.akb021_1.value=response.data.akb021_1;
			document.all.akb0201.value =response.data.akb0201;
			odin.setSelectValue("akb022_1",response.data.akb022_1);
		 	document.all.akb021_2.value=response.data.akb021_2;
			document.all.akb0202.value =response.data.akb0202;
			odin.setSelectValue("akb022_2",response.data.akb022_2);
			document.all.akb021_3.value = response.data.akb021_3;
			document.all.akb0203.value  = response.data.akb0203;
			odin.setSelectValue("akb022_3",response.data.akb022_3);
		 	document.all.akb021_4.value = response.data.akb021_4;
		    document.all.akb0204.value  = response.data.akb0204;
			odin.setSelectValue("akb022_4",response.data.akb022_4);
	}
	
	function getHospitalFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
function doAae031(obj){
	doTime(obj);
	
	if(obj.value==""){
		return false;
	}
	var thisTime = obj.value.replace(/-/g,"");
	//alert(thisTime);
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
    function doAae042(obj){
	doTime(obj);
	
	if(obj.value==""){
		return false;
	}
	var thisTime = obj.value.replace(/-/g,"");
	//alert(thisTime);
	if(thisTime<document.all.aae041.value.replace(/-/g,"")){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	 
}

function save(){

	    if(document.all.aae030.value==""){
	     	alert("开始日期不能为空！");
		    return false;
	    }
	   
	   if(document.all.akb0201.value==""){
	     	alert("就诊医院不能为空！");
		    return false;   
	    }
//	    if(document.all.aaz107.value==""){
//	     	alert("就诊医院不能为空！");
//		    return false;   
//	    }


	    document.all.flag.value="1";
	    odin.submit(document.all.DrugRecordReghosForm,success,null);
}

function update(){

	    if(document.all.aae030.value==""){
	     	alert("开始日期不能为空！");
		    return false;
	    }
	   
	   if(document.all.akb0201.value==""){
	     	alert("就诊医院不能为空！");
		    return false;   
	    }
//	    if(document.all.aaz107.value==""){
//	     	alert("就诊医院不能为空！");
//		    return false;   
//	    }
	    document.all.flag.value="3";
	    odin.submit(document.all.DrugRecordReghosForm,success,null);
}
function deleteInfo(){
		document.all.flag.value="2";
		
		odin.submit(document.all.DrugRecordReghosForm,success,null);
	}
function success(){
	alert("操作成功!");
	if(document.all.mode.value=='2'){
		setgrid1();
	}
	if(document.all.mode.value=='1'){	
	odin.reset();}
	if(document.all.mode.value=='3'){
//		setgrid1();
	}
}

function open1 (){
	document.all.akb021_1.value ='';
	document.all.akb0201.value  = '';
	document.all.akb022_1.value  = '';
}
function open2 (){
	document.all.akb021_2.value ='';
	document.all.akb0202.value  = '';
	document.all.akb022_2.value  = '';
}
function open3 (){
	document.all.akb021_3.value ='';
	document.all.akb0203.value  = '';
	document.all.akb022_3.value  = '';
}
function open4 (){
	document.all.akb021_4.value ='';
	document.all.akb0204.value  = '';
	document.all.akb022_4.value  = '';
}


function onQuery(){
	var nd = document.all.nd.value;
//	if(nd == null || nd == ""){
//		alert("请选择年份");
//	}
	var ake001 = document.all.ake001.value;
	if(ake001 == null || ake001 == ""){
		alert("请选择药品");
		return false;
	}
	var aac001 =  document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请选择人员");
		return false;
	}
	queryDrug("0",ake001,aac001,queryDrugSuccess,queryDrugFail);
	queryDrug(nd,ake001,aac001,queryDrug1Success,queryDrug1Fail);
}

function queryDrugSuccess(response){
	document.all.zy.value = response.data;
}
function queryDrugFail(response){
	odin.showErrorMessage(response);
}

function queryDrug1Success(response){
	document.all.bndzy.value = response.data;
}
function queryDrug1Fail(response){
	odin.showErrorMessage(response);
}
function setgrid1(){

	var aac001=document.all.aac001.value;
	var sql="select a.ekc207,a.aac001,a.ake021,a.ake024,a.ekc208,a.aae041,a.aae042,a.aae030,a.aae031,a.ake001,a.ekc209,a.ekc210,a.ekc211"
	+ " from KC81 a where a.aae100='1' and a.aac001="+aac001;
	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid1', params);
}
function setgrid2(){
	var flag=document.all.flagff.value;
	var aac001=document.all.aac001.value;
	var sql="select decode(a.flag,'0','新增','3','删除','4','修改') zhuangtai,b.aac003 aac003f,b.eac001 eac001f,a.ekc207 ekc207f,a.aac001 aac001f,a.ake021 ake021f,a.ake024 ake024f,a.ekc208 ekc208f,a.aae041 aae041f,a.aae042 aae042f,a.aae030 aae030f,a.aae031 aae031f,a.ake001 ake001f,a.ekc209 ekc209f,a.ekc210 ekc210f,a.ekc211 ekc211f,a.numid numidf"
	+ " from KC81_KC82 a,ac01 b where a.aac001=b.aac001 ";
	
	if(flag!=null&&flag!=''){
		sql=sql+" and a.flag='"+flag+"'";
	}
	if(aac001!=null&&aac001!=""&&aac001!=" "&&aac001!=undefined){
		sql=sql+" and a.aac001='"+aac001+"'";
	}
	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid2', params);
}
function setaaz237ff(){
	var gridItemStore=Ext.getCmp("grid2").store;
	var str="";
	var str2="";
	var str3
	for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('check')==true){
		if(str==""){
		 str=gridItemStore.data.itemAt(i).get('numidf');
		 str3=gridItemStore.data.itemAt(i).get('ekc207f');}
		 else {str=str+","+gridItemStore.data.itemAt(i).get('numidf');
		 str3=str3+","+gridItemStore.data.itemAt(i).get('ekc207f');}
		 str2=str2+"姓名："+gridItemStore.data.itemAt(i).get('aac003f')+"社保编号："+gridItemStore.data.itemAt(i).get('eac001f')+"治疗方案："+gridItemStore.data.itemAt(i).get('ekc208f');
		 }
	}
	document.all.numids.value=str;
	document.all.ekc207aa.value=str3;
	document.all.rizhi.value=str2;

}
function tongguo(){
document.all.flag.value='1';
setaaz237ff();
save3();
}
function butongguo(){
document.all.flag.value='2';
setaaz237ff();
save3();
}
function save3(){
odin.submit(DrugRecrdReg3Form,setgrid3,null);
}
function setgrid3(){
	alert("保存成功");
	var flag=document.all.ekc207aa.value;
	var sql="select decode(flag,'0','未审核','1','审核通过','2','审核不通过') aae100,a.ekc207,a.aac001,a.ake021,a.ake024,a.ekc208,a.aae041,a.aae042,a.aae030,a.aae031,a.ake001,a.ekc209,a.ekc210,a.ekc211"
	+ " from KC81 a,kc81_kc82 b where a.ekc207=b.ekc207 and flag<>0";
	if(flag!=null||flag!=''){
	 sql=sql+" and a.ekc207 in("+flag+")";
	}
	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('grid3', params);
 	setgrid2();
}


function printInfo(){
	var ekc207=document.all.ekc207.value;
	if(ekc207==""||ekc207==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010104","","ekc207 "+ekc207,true);
}

function printInfoNew(){
	var ekc207=document.all.ekc207.value;
	if(ekc207==""||ekc207==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010201","","ekc207 "+ekc207,true);
}


