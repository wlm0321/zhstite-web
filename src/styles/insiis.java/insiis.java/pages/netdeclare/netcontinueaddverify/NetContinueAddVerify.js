	var aaz001;
	var cae001;
	function getInfo(){	
	    var cae005 = document.all.cae005.value;
		if(cae005==null){
	    	cae005="";
	    }
	    if(aaz001==null){
	    	aaz001="";
	    }
	     getConAddRegInfo(aaz001,cae005,getConAddRegInfoSucc,null);
	     getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	}
	function nanhuInfo(){
		var cae005 = document.all.cae005.value;
		getOrganizationInfo2(aaz001,cae005,'330402',getOrganizationInfoSucc,null);
	}
	function xiuzhouInfo(){
		var cae005 = document.all.cae005.value;
		getOrganizationInfo2(aaz001,cae005,'330411',getOrganizationInfoSucc,null);
	}
	function doDbClick(grid1,rowIndex,event){
		var obj ={};
		obj.cae001 = grid1.store.getAt(rowIndex).get("cae001");
		var rs=window.showModalDialog(contextPath+"/pages/netdeclare/netcontinueaddverify/NetConAddReg.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	}
	
	function doDbClick_ab02(grid,rowIndex,event){
		var ds=grid.store.data;
		var aab001=ds.itemAt(rowIndex).get("aab001");
		getAaz001(aab001,getAaz001succ,null);
	}
	
	function getAaz001succ(response){
		aaz001=response.data;
		getAab301Info(aaz001, getAab301InfoSucc,null);
		getInfo();
	}
	 
	function onSave(){
		document.all.falg.value="1";
		var store = odin.ext.getCmp('grid1').store;
		var mark=true;
		odin.getGridJsonData('grid1');
		var isCheck = false;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(!rs.get('flag')==""||!rs.get('flag')==null){
	  	      		 mark=false;
	  	       }
	  	    }
		}
		if(mark){
      	      alert("请先审查！");
		}else{
			odin.getGridJsonData('grid1');
	        odin.submit(document.NetConAddRegForm,saveSuccess,null,null); 
		}
	}
	function saveFail(){
		
		document.all.falg.value="2";
		var store = odin.ext.getCmp('grid1').store;
		var isCheck = false;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(rs.get('cae009')==""||rs.get('cae009')==null){
		  	       	alert("请在备注里输入审核不通过原因！");
		  	       	return;
		  	    }
	  	    }
	  	}
		odin.getGridJsonData('grid1');
        odin.submit(document.NetConAddRegForm,fail,null); 
	}
	function saveSuccess(){
		alert("审核成功！");
				odin.reset();
		//saveToNet(cae001,suss,null);
	}
	function fail(){
		alert("审核不通过！");
				odin.reset();
	}
	function suss(){
	}
	
	function clear(){
		odin.reset();
	}
	
	function getConAddRegInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001=(response.data[i])[0];
  			grid1Data[i].data.cae003=(response.data[i])[1];
  			grid1Data[i].data.cae0005=(response.data[i])[2];
  			grid1Data[i].data.aab001 = (response.data[i])[3];
  			grid1Data[i].data.aab004 = (response.data[i])[4];
  			grid1Data[i].data.aab002=(response.data[i])[5];
  			grid1Data[i].data.aac001=(response.data[i])[6];
  			grid1Data[i].data.aac002 = (response.data[i])[7];
  			grid1Data[i].data.aac003 = (response.data[i])[8];
  			grid1Data[i].data.aac004 = (response.data[i])[9];
  			grid1Data[i].data.aac006 = (response.data[i])[10];
  			
  			grid1Data[i].data.aac007=(response.data[i])[11];
  			grid1Data[i].data.aac009=(response.data[i])[12];
  			grid1Data[i].data.aac005 = (response.data[i])[13];
  			grid1Data[i].data.aae005=(response.data[i])[14];
  			grid1Data[i].data.aae006 = (response.data[i])[15];
  			grid1Data[i].data.aac039 = (response.data[i])[16];
  			grid1Data[i].data.aac013=(response.data[i])[17];
  			grid1Data[i].data.aae035=(response.data[i])[18];
  			grid1Data[i].data.aae160=(response.data[i])[19];
  			grid1Data[i].data.aaz001=(response.data[i])[20];
  			grid1Data[i].data.aae147=(response.data[i])[21];
  			grid1Data[i].data.cae009="";
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
      
    
     function checkBar(){
     	var store = odin.ext.getCmp('grid1').store;
		var isCheck = false;
		var mark=false;
		
		var aac001="";
  	    var aae140=20;
  	    var flag=1;
    	 
		for(i=0;i<store.getCount();i++){
		  	    var rs = store.getAt(i);
		  	    if(rs.get('check')==true){
		  	    mark=true;
		  	    aac001=store.getAt(i).get('aac001');
		  	    }
		}	
		if(mark){
			
			var gridJson = odin.getGridJsonData("grid1"); 
	        checkBarMSG(gridJson,checkBarMSGSuccess,null);  
	        //ybcbxy(aac001,aae140,flag,succ,fail);
		}else{
			alert("请先勾选再审查");
		}
		
     }
     
     function checkBarMSGSuccess(response){
		var store=Ext.getCmp("grid1").store;
  		var data=new Array(response.data.length);
  		
  		for(var i=0;i<response.data.length;i++){
  			data[i]=new Ext.data.Record({}); 	
            data[i].data.check=response.data[i].check;
     		data[i].data.cae001=response.data[i].cae001;
	  		data[i].data.msg=response.data[i].msg;
	  		data[i].data.flag=response.data[i].flag;
	  		data[i].data.cae003=response.data[i].cae003;
  			data[i].data.cae0005=response.data[i].cae0005;
  			data[i].data.aab001=response.data[i].aab001;
  			data[i].data.aaz001=response.data[i].aaz001;
  			data[i].data.aab004=response.data[i].aab004;
  			data[i].data.aab002=response.data[i].aab002;
  			data[i].data.aac001=response.data[i].aac001;
  			data[i].data.aac003=response.data[i].aac003;
  			data[i].data.aac002=response.data[i].aac002;
  			data[i].data.aac004=response.data[i].aac004;
  			data[i].data.aac006=response.data[i].aac006
  			data[i].data.aac009=response.data[i].aac009;
  			data[i].data.aac039=response.data[i].aac039;
  			data[i].data.aac013=response.data[i].aac013;
  			data[i].data.aae035=response.data[i].aae035;
  			data[i].data.aae160=response.data[i].aae160;
  			data[i].data.cae009=response.data[i].cae009;
  			data[i].data.aae147=response.data[i].aae147;
			if(response.data[i].aac007==null||response.data[i].aac007==""){
				data[i].data.aac007="";
			}else{
  				data[i].data.aac007=response.data[i].aac007;
			}
				
			if(response.data[i].aac005==null||response.data[i].aac005==""){
				data[i].data.aac005="";
			}else{
  				data[i].data.aac005=response.data[i].aac005;
			}
				
			if(response.data[i].aae005==null||response.data[i].aae005==""){
				data[i].data.aae005="";
			}else{
  				data[i].data.aae005=response.data[i].aae005;
			}
			
			if(response.data[i].aae006==null||response.data[i].aae006==""){
				data[i].data.aae006="";
			}else{
  				data[i].data.aae006=response.data[i].aae006;
			}  			
  			
  		}  		
  		
  		store.removeAll();
  		store.add(data); 	 	
  		alert("审查成功!");
     }
     
     function succ(response){
    
	 }
     function fail(response){
   		   if(response !=null){
   		 	 odin.showErrorMessage(response);
   		 	 odin.reset();
   		 }
  	 }
     
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		 aaz001=rs.data.aaz001;
		var aab030=rs.data.aab030;
  		getAab301Info(aaz001, getAab301InfoSucc,null);
	}
    function getAab301InfoSucc(response){
		document.all.aab301_.value=response.data;
	//	alert(document.all.aab301_.value);
	}
	function getOrganizationInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid2").store;
        var grid2Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.aaz001 = (response.data[i])[0];
  			grid2Data[i].data.aab001 = (response.data[i])[1];
  			grid2Data[i].data.aab004 = (response.data[i])[2];
  			grid2Data[i].data.eab009 = (response.data[i])[3];
  			grid2Data[i].data.aab301 = (response.data[i])[4];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid2Data);
  		aaz001=document.all.aaz001.value;
  		if(aaz001!=""&&aaz001!=null){
	   		document.all.aab001_.value=grid2Data[0].data.aab001;
	  		document.all.aab004_.value=grid2Data[0].data.aab004; 			
  		}

	}
     

