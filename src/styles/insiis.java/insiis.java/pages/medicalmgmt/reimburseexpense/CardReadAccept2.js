var yongduka;
/*
 * 人员输入框
 */
function checkRetrieAdminAudit(response){
  
   yongduka=response.yongduka;
	if(yongduka=='0'){
	    alert("确定不用读卡？"); 
	    }
    	odin.ext.getCmp('grid1').store.removeAll();
    	document.all.aac001.value=response.aac001;
        document.all.aac003.value=response.aac003;
        document.all.eac001.value=response.eac001;
        document.all.eae020.value=response.eae020;
        document.all.aac004.value=response.aac004;
        document.all.eac001.value=response.eac001;
        document.all.aae135.value=response.aae135;
       
        
    if(yongduka=='0'){     	
    	document.all.aae030.value="";
    	document.all.aae031.value="";
    }
    queryInfo();
}    

/*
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
}	

/*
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
	 var m=Number(document.all.aae030.value.substr(5,2))+3; 
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
}

/*
 * 点击 查询
 */
function queryInfo(){
	
	if(document.all.aac001.value==""||document.all.aac001.value==null){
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
}	
function success(response){
	var grid1Store=Ext.getCmp("grid1").store;
	
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			
//  			a.eac001,y.aae030,y.aae031,y.ake013,y.aae044,
//  			a.aac003,a.aae135,a.aac004,to_char(y.aae014,'yyyy-mm-dd hh24:mi:ss'),y.aae013,
//  			y.eke058,y.aae610,y.aae145,k.aae008,k.eaz050,
//  			k.aae009,k.aae010,y.aae005,y.ekz001,y.aae600,
//  			y.aae602,y.aae604,y.aae607,y.aae606
  			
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
  		}
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);	 	  	  		 
  	document.all.ake008.value="";
    document.all.ake007.value="";
    document.all.ake006.value="";
    document.all.aae013.value="";
    document.all.ake013.value="";
    document.all.eke058.value="";
    document.all.sign.value="";
    odin.setSelectValue('sakb020','');
    odin.setSelectValue('ake013','');
	 document.all.aae030.value=new Date().format("Y-m-d");
	 var year=new Date().format("Y-m-d").substring(0,4);
	 var m=Number(new Date().format("Y-m-d").substr(5,2))+3; 
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
}


/**
 * 双击 表格
 */
function doDbClick(grid,rowIndex,event){
	document.all.sign.value="1";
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
    document.all.aae014.value=ds.itemAt(rowIndex).get("aae014");
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	document.all.eke058.value=ds.itemAt(rowIndex).get("eke058");
	odin.setSelectValue('sakb020',ds.itemAt(rowIndex).get("akb020"));
	document.all.aae044.value=ds.itemAt(rowIndex).get("akb020");	
	odin.setSelectValue('ake013',ds.itemAt(rowIndex).get("ake013"));
	document.all.ake008.value=ds.itemAt(rowIndex).get("ake008");
	document.all.ake007.value=ds.itemAt(rowIndex).get("ake007");
	document.all.ake006.value=ds.itemAt(rowIndex).get("ake006");
}

/**
 * 点击 更新
 */

function updateInfo(){
	document.all.flag.value="2";	
	var eke058=document.all.eke058.value;			
	if(eke058==null||eke058==""){
		alert("请先双击选择数据！");
		return false;
	}			
	document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");		
	document.all.aae044.value=document.all.sakb020.value;
	odin.submit(document.updatetimeForm,doSuccessupdate,null);    	  
}

function doSuccessupdate(){
	 alert("更新成功");
	 queryInfo();
	 
}
/**
 * 删除
 */
function deleteInfo(){
	document.all.flag.value="3";
	var eke058=document.all.eke058.value;	
	if(eke058==""||eke058==null){
		alert("请先双击选择数据！");
		return false;
	}		
	document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");	
	odin.submit(document.updatetimeForm,doSuccessdelete,null);    
}

function doSuccessdelete(){
	 alert("删除成功");
	 queryInfo();
}
/**
 * 新增
 */
function saveInfo(){
	document.all.flag.value="1";	
	if(document.all.flag.value==document.all.sign.value){
		alert("双击的数据 请[保存]或者[删除]按钮操作");
		return false;
	}
	if(yongduka=='1'){
		alert("请业务到 [报销业务受理模块] 办理");
		return false;
	}
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("先输入人员 请业务确认")
		return false;
	}
	if(document.all.ake013.value==""||document.all.ake013.value==null)
	  	    {
	  	       alert("报销原因不能为空");
	  	       return false;   
	  	    }
	 if(document.all.sakb020.value==""||document.all.sakb020.value==null)
	  	    {
	  	       alert("就诊医院不能为空");
	  	       return false;   
	  	    } 	
	document.all.aae030.value=document.all.aae030.value.toString().replace(/(-)/g,"");
	document.all.aae031.value=document.all.aae031.value.toString().replace(/(-)/g,"");
	odin.submit(document.updatetimeForm,doSuccesssave,null);    
}

function doSuccesssave(){
	 alert("新增成功");
	 queryInfo();
}



