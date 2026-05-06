var yongduka;

function checkRetrieAdminAudit(response){
	yongduka=response.yongduka;
	 
	if(yongduka=='0'){
	    alert("确定不用读卡？");
	    }
	    odin.formClear(document.CardReadAcceptForm);
	    //document.all.aae013.value="";
    	odin.ext.getCmp('grid1').store.removeAll();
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

/*
 * 医院输入框
 */
function openHospitalInfoCommonQuery(){
    var aac001=document.all.aac001.value;
    var aka130=document.all.aka130.value;
    var aae031=document.all.aae031.value;
    var aae030=document.all.aae030.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aae044.value=rs.aae044;   
		document.all.aaz107.value=rs.aaz107;			
		odin.setSelectValue("sakb020",rs.aae044);
	}	
}
function getInfo1(record,index){		
		document.all.aae044.value=record.get('value');
		document.all.aaz107.value=record.get('key');	 
		odin.setSelectValue("sakb020",record.get('value'));	
		
//		alert(document.all.aae044.value);
//		alert(document.all.aaz107.value);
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

/*
 * 点击 查询
 */
function queryInfo(){
	  
//   document.all('ake008').readOnly = false;
//   document.all('ake007').readOnly = false;
//   document.all('ake006').readOnly = false;
   //document.all('aae013').readOnly = false;   
   
   document.all.aae005.value="";
   document.all.ekz001_1.checked=false;
   document.all.ekz001.value="";
   document.all.aae600.value="";
//   document.all.aae601_1.checked=false;
   document.all.aae601.value="";
   document.all.aae602.value="";
//   document.all.aae603.value="";
   document.all.aae604.value="";
   document.all.aae605_1.checked=false;
   document.all.aae605.value="";
   document.all.aae606_1.checked=false;
   document.all.aae606.value="";
   document.all.aae607.value="";
   document.all.aae608.value="";
   odin.setSelectValue('aae145','');
   odin.setSelectValue('aae008','');
   odin.setSelectValue('eaz050','');
   document.all.eaz049.value=""; 
   document.all.aae009.value="";
   document.all.aae010.value="";
   
   
   
   odin.setComboReadOnly('ake013',false);
	if(document.all.aac001.value!=""&&document.all.aac001.value!="null"){
		
	}else{
		alert("请先输入人员");
		return false;
	}
	var CardReadAcceptDTO = {};      
   	if(document.all.aac001.value!=null&&document.all.aac001.value!=""){
		CardReadAcceptDTO.aac001=document.all.aac001.value;}
	else{
		CardReadAcceptDTO.aac001='0';	
	}	
	queryCardInfo(CardReadAcceptDTO,success,null);
//	document.all.ake008.value="";
//    document.all.ake007.value="";
//    document.all.ake006.value="";
    //document.all.aae013.value="";
    document.all.eke058.value="";	
    document.all.ake013.value="";
    document.all.yongduka.value='0';
    yongduka='0';
    odin.setSelectValue('sakb020','');
    odin.setSelectValue('ake013','');
  
  
  	var aae135 = document.all.aae135.value;
    getTel(aae135,getTelSuccess,getTelFail); 
    var aac001 = document.all.aac001.value;
    getEac101yb(aac001,getEac101ybSuccess,null);	
    getAae014yb(aac001,getAae014ybSuccess,null);	
    
    getBankInfo(aac001,3,getBankInfoSuccess,null);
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
//	alert(response.data);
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
  			grid1Data[i].data.eac001=response.data[i][0]; 
  			grid1Data[i].data.aae030=response.data[i][1]; 
  			grid1Data[i].data.aae031=response.data[i][2];   			
  			grid1Data[i].data.ake013=response.data[i][3];	
  			grid1Data[i].data.akb020=response.data[i][4]; 
  			grid1Data[i].data.aac003=response.data[i][5];	
  			grid1Data[i].data.aae135=response.data[i][6];  
  			grid1Data[i].data.aac004=response.data[i][7];  
  			grid1Data[i].data.aae014=response.data[i][8];  		 
//  			grid1Data[i].data.slzl='发票张数'+(response.data[i][9])+'份'+" "+'清单'+(response.data[i][10])+'份'+" "+'出院小结'+(response.data[i][11])+'份';    
//  			grid1Data[i].data.ake008=response.data[i][9];  		
//  			grid1Data[i].data.ake007=response.data[i][10];  		
//  			grid1Data[i].data.ake006=response.data[i][11];  		
  			grid1Data[i].data.aae013=response.data[i][9]; 
  			grid1Data[i].data.eke058=response.data[i][10]; 
  			grid1Data[i].data.aae610=response.data[i][11]; 
  			grid1Data[i].data.aae145=response.data[i][12];
  			grid1Data[i].data.aae008=response.data[i][13];
  			grid1Data[i].data.eaz049=response.data[i][14]; 
  			grid1Data[i].data.eaz050=response.data[i][15]; 
  			grid1Data[i].data.aae009=response.data[i][16]; 
  			grid1Data[i].data.aae010=response.data[i][17]; 
  			grid1Data[i].data.aae005=response.data[i][18]; 
  			grid1Data[i].data.ekz001=response.data[i][19]; 
  			grid1Data[i].data.aae600=response.data[i][20]; 
  			grid1Data[i].data.aae602=response.data[i][21]; 
  			grid1Data[i].data.aae604=response.data[i][22]; 
  			grid1Data[i].data.aae607=response.data[i][23]; 
  			grid1Data[i].data.aae606=response.data[i][24]; 
  			grid1Data[i].data.sfysy=response.data[i][25];
  			
//  			var aae008=response.data[i][16];
//  			if(aae008=='11'){
//  				aae008='委托银行发放';
//  			}else{
//  				aae008='现金支付';
//  			}
//  			var eaz050=response.data[i][17];
//  			if(eaz050=='1'){
//  				eaz050='绑定';
//  			}else{
//  				eaz050='自定义';
//  			}
//  			var aae009=response.data[i][18];
//  			var aae010=response.data[i][19];
//  			grid1Data[i].data.aae013=aae008+','+eaz050+','+aae009+','+aae010;
//  			alert(response.data[i][15]);
				
  		}
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);	
        
}

/*
 * 点击 保存
 */
function saveInfo(){
	
	
	
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("先输入人员 请业务确认")
		return false;
	}	
	 document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	 document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");  
//	 document.all.aae044.value=document.all.sakb020.value;
//	 alert(document.all.sakb020.value);
	 
	 var eac101 = document.all.eac101.value;
	 if(eac101 !=null && eac101 != ''){
		 if(eac101.length != 11){
	 		alert("医保联系手机只能输入11位，请检查");
	 		return false;
		 }
	 }
	 if(document.all.ekz001_1.checked){
	 	document.all.ekz001.value = "1";
	 }else{
	 	document.all.ekz001.value = "0";
	 }
	 if(document.all.aae605_1.checked){
	 	document.all.aae605.value = "1";
	 }else{
	 	document.all.aae605.value = "0";
	 }
	 if(document.all.aae606_1.checked){
	 	document.all.aae606.value = "1";
	 }else{
	 	document.all.aae606.value = "0";
	 }
	 document.all.flag.value = 2;
	 
//	 alert(document.all.aae044.value);
//	alert(document.all.aaz107.value);
	 odin.submit(document.CardReadAcceptForm,doSuccess,null);    	       	        
	  	    
}

function doSuccess(response){
	
    alert("保存成功");
//    odin.billPrint("JX03010058","","AAE610 "+response.data.aae610 ,true);
//    odin.billPrint("JX11072202","","EKE058 "+response.data.eke058 ,true);	
    queryInfo();
       
}

/**
 * 打印
 */
function printInfo(){
	
	var aae610=document.all.aae610.value;	
	if(aae610==""||aae610==null){
		alert("请先双击选择数据！");
		return false;
	}
    odin.billPrint("JX03010058","","AAE610 "+aae610 ,true);
    queryInfo();    
}


function doDbClick(grid,rowIndex,event){
   	document.all('aae030').readOnly = true;
   	document.all('aae031').readOnly = true;
   	odin.setDateReadOnly('aae030',true);
   	odin.setDateReadOnly('aae031',true);  
//   	odin.setComboReadOnly('ake013',true);
//   	odin.setComboReadOnly('sakb020',true);
  	  	
	var ds=grid.store.data;
	document.all.eac001.value=ds.itemAt(rowIndex).get("eac001");
	document.all.aae135.value=ds.itemAt(rowIndex).get("aae135");
	document.all.aac003.value=ds.itemAt(rowIndex).get("aac003");
	document.all.aac004.value=ds.itemAt(rowIndex).get("aac004");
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
	document.all.eke058.value=ds.itemAt(rowIndex).get("eke058");
	odin.setSelectValue('sakb020',ds.itemAt(rowIndex).get("akb020"));
	document.all.aae044.value=ds.itemAt(rowIndex).get("akb020");	
	odin.setSelectValue('ake013',ds.itemAt(rowIndex).get("ake013"));

	odin.setSelectValue('aae145',ds.itemAt(rowIndex).get("aae145"));
	odin.setSelectValue('eaz050',ds.itemAt(rowIndex).get("eaz050"));
	odin.setSelectValue('aae008',ds.itemAt(rowIndex).get("aae008"));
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
	if(ds.itemAt(rowIndex).get("aae005") == null){
		document.all.aae005.value = "";
	}else{
	 	document.all.aae005.value=ds.itemAt(rowIndex).get("aae005");
	}	
	if(ds.itemAt(rowIndex).get("ekz001") == null){
		document.all.ekz001.value = "";
	}else{
		if(ds.itemAt(rowIndex).get("ekz001") == '1'){
			document.all.ekz001_1.checked=true;
		}else{
			document.all.ekz001_1.checked=false;
		}
 		document.all.ekz001.value=ds.itemAt(rowIndex).get("ekz001");			
	}  
	if(ds.itemAt(rowIndex).get("aae600") == null){
		document.all.aae600.value="";
	}else{
	 	document.all.aae600.value=ds.itemAt(rowIndex).get("aae600");
	}  
 	if(ds.itemAt(rowIndex).get("aae601") == null){
		document.all.aae601.value="";
	}else{
	 	document.all.aae601.value=ds.itemAt(rowIndex).get("aae601");
	} 
 	if(ds.itemAt(rowIndex).get("aae602") == null){
		document.all.aae602.value="";
	}else{
 		document.all.aae602.value=ds.itemAt(rowIndex).get("aae602");		
	} 
 	if(ds.itemAt(rowIndex).get("aae604") == null){
		document.all.aae604.value="";
	}else{
	 	document.all.aae604.value=ds.itemAt(rowIndex).get("aae604");
	} 
 	if(ds.itemAt(rowIndex).get("aae607") == null){
		document.all.aae607.value="";
	}else{
	 	document.all.aae607.value=ds.itemAt(rowIndex).get("aae607");
	} 
 	if(ds.itemAt(rowIndex).get("aae605") == null){
		document.all.aae605.value="";
	}else{
		if(ds.itemAt(rowIndex).get("aae605") == '1'){
			document.all.aae605_1.checked=true;
		}else{
			document.all.aae605_1.checked=false;
		}
	 	document.all.aae605.value=ds.itemAt(rowIndex).get("aae605");
	} 
 	if(ds.itemAt(rowIndex).get("aae606") == null){
		document.all.aae606.value="";
	}else{
		if(ds.itemAt(rowIndex).get("aae606") == '1'){
			document.all.aae606_1.checked=true;
		}else{
			document.all.aae606_1.checked=false;
		}
	 	document.all.aae606.value=ds.itemAt(rowIndex).get("aae606");
	} 
 	if(ds.itemAt(rowIndex).get("aae608") == null){
		document.all.aae608.value=""; 
	}else{
	 	document.all.aae608.value=ds.itemAt(rowIndex).get("aae608"); 
	} 
	
	if(ds.itemAt(rowIndex).get("aae610") == null){
		document.all.aae610.value=""; 
	}else{
	 	document.all.aae610.value=ds.itemAt(rowIndex).get("aae610"); 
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
//		getEac014(aac001,getEac014Success,null);
//		getEaz050(aac001,getEaz050Success,null);
//		getEaz049(aac001,getEaz049Success,null);
//		getAae010(aac001,getAae010Success,null);
		getBankInfo(aac001,eaz050,getBankInfoSuccess,null);
	}
}

function getEac014Success(response){
	if(response.data != ''){
		document.all.aae009.value=response.data;
	}
}
function getEaz050Success(response){
	if(response.data != ''){
		if(response.data != '1'){
			document.all('aae008').readOnly = true;
			//document.all('eaz049').readOnly = true;
			document.all('eaz050').readOnly = true;
			document.all('aae009').readOnly = true;
			document.all('aae010').readOnly = true;
		}
		document.all.eaz050.value=response.data;
	}
}
function getEaz049Success(response){
	if(response.data != ''){
		//document.all.eaz049.value=response.data;
		document.all.aae008.value=response.data;
	}
}
function getAae010Success(response){
	if(response.data != ''){
		document.all.aae010.value=response.data;
	}
}

function update(){
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("先输入人员 请业务确认")
		return false;
	}	
	 document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	 document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");  
	 document.all.aae044.value=document.all.sakb020.value;
	 
	 var eac101 = document.all.eac101.value;
	 if(eac101 !=null && eac101 != ''){
		 if(eac101.length != 11){
	 		alert("医保联系手机只能输入11位，请检查");
	 		return false;
		 }
	 }
	 if(document.all.ekz001_1.checked){
	 	document.all.ekz001.value = "1";
	 }else{
	 	document.all.ekz001.value = "0";
	 }
	 if(document.all.aae605_1.checked){
	 	document.all.aae605.value = "1";
	 }else{
	 	document.all.aae605.value = "0";
	 }
	 if(document.all.aae606_1.checked){
	 	document.all.aae606.value = "1";
	 }else{
	 	document.all.aae606.value = "0";
	 }
	 document.all.flag.value = 1;
	 
	 odin.submit(document.CardReadAcceptForm,doSuccess,doFail);  
	
	
}

function changeBank(){
//	alert("1111");
	var aac001 = document.all.aac001.value;
	var type = null;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/mailaddressadmin/mailaddressadmin.jsp?aac001="+aac001+"&&type="+type,null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
//		if(rs.aae009){// 银行账号
//			if(document.all.aae145.value=='11'){
//				document.all.aae006.value=rs.aae009+"; "+rs.aae010;
//			}
//			else{
//				document.all.aae006.value=rs.eaz049+"; "+rs.aae009+"; "+rs.aae010;
//			}
//			document.all.eke100.value=rs.eke100;
//		}
		odin.setSelectValue('aae145',rs.aae145);
   		odin.setSelectValue('aae008',rs.aae008);
   		odin.setSelectValue('eaz050',rs.eaz050);
   		document.all.aae009.value=rs.aae009;
   		document.all.aae010.value=rs.aae010;
	}
	
}

function doFail(response){
	odin.showErrorMessage(response);
}

function deleteywsl(response){
	alert("111");
	var aae610 = document.all.aae610.value;
	var sfysy = document.all.sfysy.value;
	alert(sfysy);
	if(sfysy == null || sfysy == "" || sfysy == '已使用' ){
		alert("该受理单是新建的或者是已使用的，不能删除");
		return false;
	}else{
		if(aae610 != null && aae610 != ""){
			del(aae610,delSuccess,delFail);
		}else{
			alert("受理单号有误");
			return false;
		}
	}
	
	
}

function delSuccess(response){
	alert("删除成功");
	queryInfo();
}
function delFail(response){
	odin.showErrorMessage(response);
}


