	
	var aac001;
	function findPersonInfo(response){
	  aac001=response.aac001;
	  document.all.aac001.value = aac001;
	  
	   var eac001=response.eac001;
	 var aac003=response.aac003;
	 var aae135=response.aae135;
	   document.all.eac0001.value = eac001;
	    document.all.aac0003.value = aac003;
	     document.all.aae0135.value = aae135;
	    
      if(aac001!=""){
        // findById(aac001,findByIdSuccess,null);   
        getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null); 
 	  }
	}
	
	function search(){
		var aae140 = document.all.aae1400.value;
		if(aac001!=null&&aac001!=""){
			findById(aac001,aae140,findByIdSuccess,null);
		}
	}
	
	function getAae140KeyAndValueSuccess(response){
    		odin.reSetSelectData('aae1400',response.data);
    		odin.setSelectValue('aae1400',response.data[0].key);
    		var aae140=response.data[0].value;
    }
	
//	function getAae140KeyAndValueSuccess(response){
//       odin.reSetSelectData('aae1400',response.data);	
//	   //var aae140=document.all.aae1400.value;  
//	   var aae140;
//	   if (odin.cueSelectArrayData.length > 0) {
//			eval("window." + aae140 + "_select = odin.cueSelectArrayData; ");
//	   }
//       if(eval("window."+aae140+"_select")){
//            sel_data  = eval(aae140+"_select");
//            for(i=0;i<sel_data.length;i++){
//                if(sel_data[i][1] == value){
//                    rid.store.getAt(row).set(aae140,sel_data[i][0]);
//                }
//            }
//       }
//   }
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('grid1'));
	}
	function doRemoveAll(){
	 odin.doFilterGridCueData(Ext.getCmp('grid1'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function findByIdSuccess(response){
		var date=SysParam.opym; 
    	var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check = true;
  			grid1Data[i].data.aaz159=(response.data[i])[0];
  			grid1Data[i].data.aae14000=(response.data[i])[1];
  			grid1Data[i].data.aae030=(response.data[i])[2];
  			grid1Data[i].data.aic0001 = (response.data[i])[3];
  			grid1Data[i].data.aic0002 = (response.data[i])[4];
  			grid1Data[i].data.aac033=(response.data[i])[5];
  			grid1Data[i].data.aae026=(response.data[i])[6];
  			grid1Data[i].data.eac070=(response.data[i])[7];
  			grid1Data[i].data.aac008=(response.data[i])[8];
  			grid1Data[i].data.aab050=(response.data[i])[9];
  			grid1Data[i].data.eac115=(response.data[i])[10];
  			grid1Data[i].data.aae035=date;
  			grid1Data[i].data.aae160="视同年限修改";
  			
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
	
	function onSave(){
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
  	    		if(rs.get('aae035')==""&&rs.get('aae160')==""){
		  	    	alert("变更日期，变更原因不能为空！");
		  	    	return;
	  	    	}
	  	    	
	  	    }
	  	   
//	  	    	if(rs.get('aae035')==""){
//		  	    	alert("变更日期不能为空");
//		  	    	return;
//	  	    	}
	  	   
//	  	    	if(rs.get('aae035')==""){
//		  	    	alert("变更日期不能为空");
//		  	    	return;
//	  	    	}
	  	}
	  	odin.getGridJsonData("grid1");
        odin.submit(document.ViewYearPersonModifyForm,saveSuccess,null);  
		
	}
	
	function saveSuccess(){
		alert("保存成功！");
		odin.reset();
		
	}
	function clear(){
	  odin.reset();
	}
	function afterChange(){}
		

