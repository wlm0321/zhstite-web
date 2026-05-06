	var aaz001;
	var cae005;
	var aae135;
	var aac001;
	var cae001;
	function findPersonInfo(response){
	  aac001=response.aac001;
//	  document.all.aac001.value = aac001;
//	  
//	  var eac001=response.eac001;
//	 var aac003=response.aac003;
//	 var aae135=response.aae135;
//	   document.all.eac001.value = eac001;
//	    document.all.aac003.value = aac003;
//	     document.all.aae135.value = aae135;
      if(aac001!=""&&aac001!=null){
      	var aaz001="";
      	var cae005="";
      	getPerInsuerTerminatInfo(aac001,aaz001,cae005,getPerInsuerTerminatInfoSucc,null);
      }
     
	}
	
	//////////////////////智能获取单位信息/////////////////////////////////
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
	function getInfo(){	
	    var cae005 = document.all.cae005.value;
	    if(aac001==null){
	    	aac001="";
	    }
	    if(cae005==null){
	    	cae005="";
	    }
	    if(aaz001==null){
	    	aaz001="";
	    }
	    getPerInsuerTerminatInfo(aac001,aaz001,cae005,getPerInsuerTerminatInfoSucc,null);
      	 getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	}
	function nanhuInfo(){
		var cae005 = document.all.cae005.value;
		 aaz001 = document.all.aaz001.value;
		getOrganizationInfo2(aaz001,cae005,'330402',getOrganizationInfoSucc,null);
	}
	function xiuzhouInfo(){
		var cae005 = document.all.cae005.value;
		aaz001 = document.all.aaz001.value;
		getOrganizationInfo2(aaz001,cae005,'330411',getOrganizationInfoSucc,null);
	}
	function save(){
		
		document.all.falg.value="1";
		var mark=true;
		var store = odin.ext.getCmp('grid1').store;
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
			odin.submit(document.NetInsureTerminatForm,saveSuccess,null); 
			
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
        odin.submit(document.NetInsureTerminatForm,fail,null); 
	}
	function saveSuccess(){
		alert("审核成功！");
		//saveToNet(cae001,suss,null);
		odin.reset();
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
	
	
//	var aac001_1;
	function getPerInsuerTerminatInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
//  			if(aac001_1==(response.data[i])[3]){
//  				grid1Data[i].data.check=false;
//  				grid1Data[i].data.error = "人员重复！";
//  			}else{
//  				grid1Data[i].data.check=true;
//  			}
			grid1Data[i].data.check=false;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001 = (response.data[i])[0];
  			grid1Data[i].data.cae0005=(response.data[i])[1];
  			grid1Data[i].data.eac001 = (response.data[i])[2];
//  			aac001_1 = (response.data[i])[3];
  			grid1Data[i].data.aac001 = (response.data[i])[3];
  			grid1Data[i].data.aab001 = (response.data[i])[4];
  			grid1Data[i].data.aab004 = (response.data[i])[5];
  			grid1Data[i].data.aac003 = (response.data[i])[6];
  			grid1Data[i].data.aae135=(response.data[i])[7];
  			grid1Data[i].data.aae035 = (response.data[i])[8];
  			grid1Data[i].data.aae160s=(response.data[i])[9];
  			grid1Data[i].data.aaz001 = (response.data[i])[10];
  			grid1Data[i].data.aae160=(response.data[i])[11];
  			grid1Data[i].data.cae009="";
  			aae135=(response.data[i])[7];
  			
  		
  	}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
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
  		//aaz001=document.all.aaz001.value;
  		if(aaz001!=""&&aaz001!=null){
	   		document.all.aab001_.value=grid2Data[0].data.aab001;
	  		document.all.aab004_.value=grid2Data[0].data.aab004; 			
  		}

	}
	
     
     function check(){
     	var store = odin.ext.getCmp('grid1').store;
	  	var mark=false;
		for(var i=0;i<store.getCount();i++){
		  	rs=store.getAt(i);
		  	if(rs.get('check')==true){
				  mark=true;
		  	}
		}
		if(mark){
	        var gridJson = odin.getGridJsonData("grid1"); 
	        getError(gridJson,getErrorSuccess,null);  
 			
		}else{
			alert("先勾选再审查！！！");
		}
    }

     function getErrorSuccess(response){
     	var store=Ext.getCmp("grid1").store;
  		var data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			data[i]=new Ext.data.Record({}); 	
            data[i].data.check=response.data[i].check;
     		data[i].data.cae001=response.data[i].cae001;
	  		data[i].data.error=response.data[i].error;
	  		data[i].data.flag=response.data[i].flag;
  			data[i].data.cae0005=response.data[i].cae0005;
  			data[i].data.eac001=response.data[i].eac001;
  			data[i].data.aac001=response.data[i].aac001;
  			data[i].data.aab001=response.data[i].aab001;
  			data[i].data.aab004=response.data[i].aab004;
  			data[i].data.aaz001=response.data[i].aaz001;
  			data[i].data.aac003=response.data[i].aac003;
  			data[i].data.aae135=response.data[i].aae135;
  			data[i].data.aae035=response.data[i].aae035;
  			data[i].data.aae160=response.data[i].aae160;
  			data[i].data.cae009=response.data[i].cae009;
  			data[i].data.aae160s=response.data[i].aae160s;
  		}  		
  		
  		store.removeAll();
  		store.add(data); 	 	
  		alert("审查成功!");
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
     function doDbClick(grid1,rowIndex,event){
		var obj ={};
		obj.aaz001 = grid1.store.getAt(rowIndex).get("aaz001");
		obj.aae135 = grid1.store.getAt(rowIndex).get("aae135");		
		var rs=window.showModalDialog(contextPath+"/pages/netdeclare/netinsureterminat/NetPerInsure.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	}

