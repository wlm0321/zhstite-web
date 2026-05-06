var yongduka;

function checkRetrieAdminAudit(response){
	yongduka=response.yongduka;
	 
	if(yongduka=='0'){
	    alert("确定不用读卡？");
    }
    odin.formClear(document.ComInsAcceptForm);
    //document.all.aae013.value="";
	odin.ext.getCmp('grid1').store.removeAll();
	//document.all.eke009.value=response.eke009;
    //document.all.eke010.value=response.eke010;
    
	document.all.aac001.value=response.aac001;
    document.all.aac003.value=response.aac003;
    document.all.eac001.value=response.eac001;
    document.all.eae020.value=response.eae020;
    document.all.aac004.value=response.aac004;
    document.all.eac001.value=response.eac001;
    document.all.aae135.value=response.aae135;
    if(yongduka=='0'){
   		odin.ext.getCmp('aae030').disable();
   		odin.ext.getCmp('aae031').disable();
	} 
	if(yongduka=='1'){
		odin.ext.getCmp('aae030').enable();
		odin.ext.getCmp('aae031').enable(); 	
		document.all.aae030.value=new Date().format("Y-m-d");
		var year=new Date().format("Y-m-d").substring(0,4);
		var m=Number(new Date().format("Y-m-d").substr(5,2))+1; 
		document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
    }  
      
	queryInfo();
}    

/**
 * 清空 
 */
function qingKong(){
	odin.reset();
}

/**
 * 时间控制 
 */
function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			time(obj);		
		}
}
function time(obj){
	    var start1=document.all.aae030.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae030.value="";
       	}
	   var startDate=document.all.aae030.value;
	   var date=SysParam.sysdate;
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			alert("不能大于今天!");
			document.all.aae030.value=sysdate;			
		}	
			   	 
	 var year=document.all.aae030.value.substring(0,4);
	 var m=Number(document.all.aae030.value.substr(5,2))+1; 
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
}

/**
 * 时间控制 
 */
function doTab2(obj){
		if(window.event.keyCode == "0x09"){
			time1(obj);		
		}
}
function time1(obj){
	   var ake007=document.all.ake007.value;
	   var date=SysParam.sysdate;
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((ake007!="")&&(ake007>sysdate)){
			alert("不能大于今天!");
			document.all.ake007.value=sysdate;			
		}
}

function getAae129(){
	odin.setSelectValue("aae129","");
	var aae128= document.all.aae128.value;
	odin.loadDataForSelectStore('aae129','AAE129',aae128,null,true);
}

/*
 * 点击 查询
 */
function queryInfo(){
	
   	document.all.aac003s.value="";
   	document.all.aae135s.value="";
   	odin.setSelectValue('aaa170','');
   	document.all.ake007.value="";
   	document.all.aae019.value="";
   	odin.setSelectValue('aae128','');
   	odin.setSelectValue('aae129','');
   	document.all.ake024.value="";
   	odin.setSelectValue('aae145','');
   	odin.setSelectValue('aae008','');
   	odin.setSelectValue('eaz050','');
   	document.all.eaz049.value=""; 
   	document.all.aae009.value="";
   	document.all.aae010.value="";
	
	if(document.all.aac001.value!=""&&document.all.aac001.value!="null"){
		
	}else{
		alert("请先输入人员");
		return false;
	}
	var ComInsAcceptDTO = {};      
   	if(document.all.aac001.value!=null&&document.all.aac001.value!=""){
		ComInsAcceptDTO.aac001=document.all.aac001.value;}
	else{
		ComInsAcceptDTO.aac001='0';	
	}	
	queryAcceptInfo(ComInsAcceptDTO,success,null);
	
    document.all.yongduka.value='0';
    yongduka='0';
  
  	var aae135 = document.all.aae135.value;
    getTel(aae135,getTelSuccess,getTelFail); 
    var aac001 = document.all.aac001.value;
    getEac101yb(aac001,getEac101ybSuccess,null);
    getAae014yb(aac001,getAae014ybSuccess,null);
    
    getBankInfo(aac001,3,getBankInfoSuccess,null);
    
    var mrriDTO = {};
	mrriDTO.aac001=document.all.aac001.value;
	mrriDTO.aae030=new Date().format("Y-m-d");
	mrriDTO.aae031=new Date().format("Y-m-d");
	mrriDTO.flag='0';
	queryQualification(mrriDTO,queryQualificationSuccess,null);
}

function queryQualificationSuccess(response){
	if(response.data.dqdyzt=='1'){
		if(!confirm("该人员在当前就诊时间段不享受相应医疗待遇,继续操作请点确认，否则点取消")){
			odin.reset();
			return;
		}
	}
	var person = {};
	person.aac001 = document.all.aac001.value;
	person.eae020 = document.all.eae020.value;
	var	aae031=new Date().format("Y-m-d");
	person.aae031 = aae031.toString().replace(/(-)/g,"");
	personSelected(person);
	if(response.data.yldyflag!='1'){
		if(!confirm("该人员当前时间不享受职工医保待遇,继续操作请点确认，否则点取消")){
			odin.reset();
			return;
		}
	}
	if(response.data.kydto!=null&&response.data.kydto!=''){
		var key=response.data.kydto.key;
		var value=response.data.kydto.value;
		if(key!='9'){//白名单不用提示
			alert("该人员已列入了"+value+"，请注意");
			if(key=='5'){//黑名单人员不能报销
				document.all.aae031.value="";
			}
			return;
		}
	}
	if(response.data.blackflag=='3'){
		alert("该人员所在单位为非正常户，不能报销");
		document.all.aae031.value="";
		return false;
	}
	document.all.akc021.value=response.data.akc021;
	document.all.eae020.value=response.data.eae020;
}

function getTelSuccess(response){
	if(response.data == null){
		
	}else{
		document.all.aae0052.value = response.data;
	}
}

function getTelFail(response){
	odin.showErrorMessage(response);
}

function getEac101ybSuccess(response){
	if(response.data == null){
		
	}else{
		document.all.eac101.value = response.data;	
	}
}

function getAae014ybSuccess(response){
	if(response.data == null){
		
	}else{
		document.all.aae0142.value = response.data;
	}
}

function getBankInfoSuccess(response){
	//odin.setSelectValue("eaz049",'');
	odin.setSelectValue("aae008",'');
	document.all.eaz049.value = '';
	document.all.aae009.value = '';
	document.all.aae010.value = '';
	document.all.eke100.value = '';
	
	var eke100 = response.data.eke100;
	var aae145 = response.data.aae145;
	var eaz050 = response.data.eaz050;
	var aae008 = response.data.aae008;
	var eaz049 = response.data.eaz049;
	var aae009 = response.data.aae009;
	var aae010 = response.data.aae010;
	if(aae145 == '11' || aae145 == '51'){
//		document.all.aae145.value = '11';
		odin.setSelectValue("aae145",'11');
		
		odin.setSelectValue("eaz050",eaz050);
		odin.setSelectValue("aae008",aae008);
		document.all.eke100.value = eke100;
		//odin.setSelectValue("eaz049",eaz049);
		document.all.eaz049.value = eaz049;
		document.all.aae009.value = aae009;
		document.all.aae010.value = aae010;
	}
	
}


function success(response){
	
	var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});		
  			grid1Data[i].data.ekc001=response.data[i][0]; 
  			grid1Data[i].data.aae127=response.data[i][1];
  			grid1Data[i].data.aae030=response.data[i][2];
  			grid1Data[i].data.aae031=response.data[i][3];   			
  			grid1Data[i].data.aac003=response.data[i][4];	
  			grid1Data[i].data.aae135=response.data[i][5]; 
  			grid1Data[i].data.aaa170=response.data[i][6];  
  			grid1Data[i].data.aae128=response.data[i][7]; 
  			grid1Data[i].data.aae129=response.data[i][8]; 
  			grid1Data[i].data.ake007=response.data[i][9];  
  			grid1Data[i].data.aae019=response.data[i][10];  		 
  			grid1Data[i].data.ake024=response.data[i][11]; 
  			grid1Data[i].data.aae145=response.data[i][12];
  			grid1Data[i].data.aae008=response.data[i][13];
  			grid1Data[i].data.eaz049=response.data[i][14]; 
  			grid1Data[i].data.eaz050=response.data[i][15]; 
  			grid1Data[i].data.aae009=response.data[i][16];
  			grid1Data[i].data.aae010=response.data[i][17];
  			grid1Data[i].data.eke009=response.data[i][18];
  			grid1Data[i].data.eke010=response.data[i][19];
  			response.data[i][18];
  			if(response.data[i][18]=='已'){
  				grid1Data[i].data.sfysy='已使用';
  			} else {
  				grid1Data[i].data.sfysy='未使用';
  			}
  		}
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);	
        
}

/**function rerepeat(){
	
	 var ComInsAcceptDTO = {};
	ComInsAcceptDTO.aac001=document.all.aac001.value;
	ComInsAcceptDTO.eke009=document.all.eke009.value;
	ComInsAcceptDTO.eke010=document.all.eke010.value;
	ComInsAcceptDTO.ekc001=document.all.ekc001.value;
	repeat(ComInsAcceptDTO,rerepeatSuccess,rerepeatfail);
	
	 
}
function rerepeatSuccess(){
	document.all.aaa.value='2';
}
function rerepeatfail(response){
	
	document.all.aaa.value='1';
	odin.showErrorMessage(response);
	
	return;
}
**/
/*
 * 点击 新增
 */
function addInfo(){
	   
 //    rerepeat(); 
     
     	
     	if(yongduka=='0'){
    	document.all.aae030.value='';
    	document.all.aae031.value='';
   		odin.ext.getCmp('aae030').disable();
   		odin.ext.getCmp('aae031').disable();
	  }
	document.all.ekc001.value=0;
	document.all.operatename.value="新增";
	save();
	    
	
	
}

/**function rerepeatupdate(){
	var ComInsAcceptDTO = {};
	ComInsAcceptDTO.aac001=document.all.aac001.value;
	ComInsAcceptDTO.eke009=document.all.eke009.value;
	ComInsAcceptDTO.eke010=document.all.eke010.value;
	ComInsAcceptDTO.ekc001=document.all.ekc001.value;
	
	repeatUpdate(ComInsAcceptDTO,rerepeatupdatetSuccess,rerepeatupdatefail);
}
**/

/*function rerepeatupdatetSuccess(response){
	document.all.aaa.value='2';

}
*/

/*function rerepeatupdatefail(response){
	document.all.aaa.value='1';
	odin.showErrorMessage(response);
	
	return;
}
*/

/*
 * 点击 更新
 */
function saveInfo(){
//	 rerepeatupdate();
//	 upsave();

     var ekc001=document.all.ekc001.value;
	     if(ekc001>0){
		      if(confirm(' 是否确认对受理单<'+ekc001+'>进行更新?')){
			    document.all.operatename.value="更新";
		          if(yongduka=='0'){
		    	     document.all.aae030.value='';
		    	     document.all.aae031.value='';
		   		    odin.ext.getCmp('aae030').disable();
		   		    odin.ext.getCmp('aae031').disable();
			}
			save();
		      }
	     }
}
/*function upsave(){
	
	
		if(document.all.aaa.value=='1'){
	 	return;
	 }else if(document.all.aaa.value=='2') {
	 	var ekc001=document.all.ekc001.value;
	     if(ekc001>0){
		      if(confirm(' 是否确认对受理单<'+ekc001+'>进行更新?')){
			    document.all.operatename.value="更新";
		          if(yongduka=='0'){
		    	     document.all.aae030.value='';
		    	     document.all.aae031.value='';
		   		    odin.ext.getCmp('aae030').disable();
		   		    odin.ext.getCmp('aae031').disable();
			}
			save();
			document.all.aaa.value='1';
		}
	}
	
	 }
	 
	
}
* */

/**
 * 点击 删除
 */
function deleteInfo(){
	var ekc001=document.all.ekc001.value;
	var sfysy=document.all.sfysy.value;
	if(ekc001<=0||ekc001==''||ekc001==null){
		alert("请选择要删除的受理单！");
		return false;
	}
	else{
		if(sfysy == null || sfysy == "" || sfysy == '已使用' ){
		alert("该受理单是新建的或者是已使用的，不能删除");
		return false;
		}
		if(confirm(' 是否确认删除受理单<'+ekc001+'>?')){
			document.all.operatename.value="删除";
			document.all.ekc001.value=-1*ekc001;
			save();
		}
	}
}


function save(){
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("先输入人员 请业务确认")
		return false;
	}	
	 document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	 document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");
	 document.all.ake007.value=document.all.ake007.value.toString().replace(/(-)/g,"");  
	 
	 var eac101 = document.all.eac101.value;
	 if(eac101 !=null && eac101 != ''){
		 if(eac101.length != 11){
	 		alert("医保联系手机只能输入11位，请检查");
	 		return false;
		 }
	 }
	 
	 odin.submit(document.ComInsAcceptForm,doSuccess,null);
}

function doSuccess(response){
	var operatename=document.all.operatename.value;
    alert(operatename+"成功");
    if(operatename != "删除"){
	    odin.billPrint("JX03010069",""," EKC001 " + response.data ,true);
    }
    queryInfo();
    
}

function printInfo(){
	
	var ekc001=document.all.ekc001.value;	
	if(ekc001==""||ekc001==null){
		alert("请先双击选择数据！");
		return false;
	}
    odin.billPrint("JX03010069",""," EKC001 "+ekc001 ,true);
    queryInfo();
}

function doDbClick(grid,rowIndex,event){
   	document.all('aae030').readOnly = true;
   	document.all('aae031').readOnly = true;
   	odin.setDateReadOnly('aae030',true);
   	odin.setDateReadOnly('aae031',true);  
  	  	
	var ds=grid.store.data;
	if(ds.itemAt(rowIndex).get("aae030")===null){
	  document.all.aae030.value=""	  	
	}else{	
	   document.all.aae030.value=ds.itemAt(rowIndex).get("aae030").toString().substring(0,4)+"-"+ds.itemAt(rowIndex).get("aae030").toString().substring(4,6)+"-"+ds.itemAt(rowIndex).get("aae030").toString().substring(8,6);	
	}
	if(ds.itemAt(rowIndex).get("aae031")===null){
		 document.all.aae031.value="";	 
	}else{
	   document.all.aae031.value=ds.itemAt(rowIndex).get("aae031").toString().substring(0,4)+"-"+ds.itemAt(rowIndex).get("aae031").toString().substring(4,6)+"-"+ds.itemAt(rowIndex).get("aae031").toString().substring(8,6);	
	}
	document.all.aac003s.value=ds.itemAt(rowIndex).get("aac003");
	document.all.aae135s.value=ds.itemAt(rowIndex).get("aae135");
	odin.setSelectValue('aaa170',ds.itemAt(rowIndex).get("aaa170"));
	document.all.ake007.value=ds.itemAt(rowIndex).get("ake007");
	document.all.aae019.value=ds.itemAt(rowIndex).get("aae019");
	odin.setSelectValue('aae128',ds.itemAt(rowIndex).get("aae128"));
	odin.setSelectValue('aae129',ds.itemAt(rowIndex).get("aae129"));
	document.all.ake024.value=ds.itemAt(rowIndex).get("ake024");
	odin.setSelectValue('eaz050',ds.itemAt(rowIndex).get("eaz050"));
	odin.setSelectValue('aae008',ds.itemAt(rowIndex).get("aae008"));
	document.all.eke009.value=ds.itemAt(rowIndex).get("eke009");
	document.all.eke010.value=ds.itemAt(rowIndex).get("eke010");
	if(ds.itemAt(rowIndex).get("aae009") == null ){
		document.all.aae009.value="";
	}else{
		document.all.aae009.value=ds.itemAt(rowIndex).get("aae009");	
	}
	if(ds.itemAt(rowIndex).get("aae010") == null){
		document.all.aae010.value="";
	}else{
		document.all.aae010.value=ds.itemAt(rowIndex).get("aae010");
	}
	if(ds.itemAt(rowIndex).get("ekc001") == null){
		document.all.ekc001.value=""; 
	}else{
	 	document.all.ekc001.value=ds.itemAt(rowIndex).get("ekc001"); 
	} 
	if(ds.itemAt(rowIndex).get("sfysy") == null){
		document.all.sfysy.value=""; 
	}else{
	 	document.all.sfysy.value=ds.itemAt(rowIndex).get("sfysy"); 
	} 
 	
 	  
}

function getbank(){
	var aae145 = document.all.aae145.value;
	var aac001 = document.all.aac001.value;
	if(aae145 != null && aae145 == '11'){
		getBankInfo(aac001,3,getBankInfoSuccess,null);
	}else{
		odin.setSelectValue("eaz050",'');
		odin.setSelectValue("aae008",'');
		document.all.eaz049.value = '';
		document.all.aae009.value = '';
		document.all.aae010.value = '';
		
		odin.setComboReadOnly("eaz050",true);
	}
}

function getbank2(){
	var aae145 = document.all.aae145.value;
	var aac001 = document.all.aac001.value;
	var eaz050 = document.all.eaz050.value;
	if(aae145 != null && aae145 == '11'){
		getBankInfo(aac001,eaz050,getBankInfoSuccess,null);
	}
}


function changeBank(){
	var aac001 = document.all.aac001.value;
	var type = null;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/mailaddressadmin/mailaddressadmin.jsp?aac001="+aac001+"&&type="+type,null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		odin.setSelectValue('aae145',rs.aae145);
   		odin.setSelectValue('aae008',rs.aae008);
   		odin.setSelectValue('eaz050',rs.eaz050);
   		document.all.aae009.value=rs.aae009;
   		document.all.aae010.value=rs.aae010;
	}
	
}



