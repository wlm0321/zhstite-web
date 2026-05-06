	function openHospitalInfoCommonQuery(){
  	    var flag="1";
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c="+flag+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
		}	
	}
	
	function query(){
	//	if(document.all.eac001.value=="")
	//  	    {
	//  	       alert("社保编号不能为空");
	//  	       return false;   
	//  	    }
		var eac001=document.all.eac001.value;
		var aaz107=document.all.akb020.value;
		var akc190=document.all.akc190.value;
		var eke066=document.all.eke066.value;
		var yszw=document.all.yszw.value;
		var qfDTO = {};
		qfDTO.eac001=document.all.eac001.value;
  		qfDTO.eke066=document.all.eke066.value;
  		qfDTO.aaz107=document.all.akb020.value;
  		qfDTO.akc190=document.all.akc190.value;
  		qfDTO.aac003=document.all.aac003.value;
		qfDTO.aae135=document.all.aae135.value;
		qfDTO.yszw=document.all.yszw.value;
		qfDTO.ybbj=document.all.ybbj.value;
  		queryFingerprintAlter(qfDTO,queryFingerprintAlterSuccess,null); 			
  	}
  	
	function queryFingerprintAlterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.aaz107=(response.data[i])[2];
  			grid1Data[i].data.akc190=(response.data[i])[3];
  			grid1Data[i].data.ekz024=(response.data[i])[4];
  			grid1Data[i].data.ake023=(response.data[i])[5];	
  			grid1Data[i].data.ekc004=(response.data[i])[6];	
  			grid1Data[i].data.aae030=(response.data[i])[7];
  			grid1Data[i].data.aaz217=(response.data[i])[10];
  			grid1Data[i].data.ekc006=(response.data[i])[8];						
  			grid1Data[i].data.eke066=(response.data[i])[9];
  			grid1Data[i].data.eke066_str=(response.data[i])[9];
  			grid1Data[i].data.aac001=(response.data[i])[11];			
  			grid1Data[i].data.ekz023="";
  		}		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 function save(){
  	 	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid1");	 
	        odin.submit(document.FingerprintAlterApplyForm1,doSuccess,null);  
	    }
	}
	function doSuccess(){
  		alert("保存成功");
  		query();
  	}

