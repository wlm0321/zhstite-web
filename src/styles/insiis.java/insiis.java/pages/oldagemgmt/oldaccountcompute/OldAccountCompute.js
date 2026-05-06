
	var aac001;
	function findPersonInfo(response){
	  aac001=response.aac001;
	  var eac001=response.eac001;
	  var aac003=response.aac003;
	  var aae135=response.aae135;
	  
	  document.all.aac001.value = aac001;
	   document.all.eac001.value = eac001;
	    document.all.aac003.value = aac003;
	     document.all.aae135.value = aae135;
      if(aac001!=""){
        // findById(aac001,findByIdSuccess,null);   
        getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null); 
        
 	  }
	}
	
	function getAae140KeyAndValueSuccess(response){
       odin.reSetSelectData('aae140',response.data);	
	   var aae140=document.all.aae140.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window." + aae140 + "_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window."+aae140+"_select")){
            sel_data  = eval(aae140+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(aae140,sel_data[i][0]);
                }
            }
       }
       var filter = "aaa102 in('10','11','13','12','17')";
       odin.loadDataForSelectStore('aae140','AAE140',null,filter);
   }
   
   function getAaz159ByIdSuccess(response){
		document.all.aaz159.value = response.data;
		odin.submit(document.OldAccountComForm,saveSuccess,null);  
   }
   
	function onSave(){
		var aae140 = document.all.aae140.value;
		getAaz159ById(aac001,aae140,getAaz159ByIdSuccess,null);
		
	}
	function clear(){
	  odin.reset();
	}
	
	function saveSuccess(){
		alert("保存成功！");
		odin.reset();
	}
	
	


