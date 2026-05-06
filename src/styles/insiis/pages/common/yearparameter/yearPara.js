//取得年度信息
	function getYearAll(){
	  	var eaa024 = document.all.eaa024.value;
	  	getYear(eaa024,getAa03AllSuccess,null);
	}
   	function getAa03AllSuccess(response){
  		var aa03Store=Ext.getCmp("aa03").store;
  		var aa03Data=new Array(response.data.length);
        //alert(response.data.length);
        for(var i=0;i<response.data.length;i++){
  			aa03Data[i]=new Ext.data.Record({});
  			aa03Data[i].data.eaz074=response.data[i].eaz074;
  			aa03Data[i].data.aae001=response.data[i].aae001;
  			aa03Data[i].data.aae041=response.data[i].aae041;
  			aa03Data[i].data.aae042=response.data[i].aae042;
  			aa03Data[i].data.eaa024=response.data[i].eaa024;
  		}
  		aa03Store.removeAll();
  		aa03Store.add(aa03Data);
  	}  
   //双击显示	  		
   function doRowDClick(){
		var grid=Ext.getCmp('aa03');
		var record=grid.getSelectionModel().getSelections()[0];
		var eaz074 = record.data.eaz074;
		getYearOne(eaz074,getAa03Success,getAa03Err);
	}	  	
	//取得信息成功  	
   	function getAa03Success(response){
   		document.all.eaz074.value = response.data.eaz074;
   	    document.all.aae001.value = response.data.aae001;
   	    document.all.aae041.value = response.data.aae041;
   	    document.all.aae042.value = response.data.aae042;
   	    odin.setSelectValue("eaa024",response.data.eaa024);
  	}  	
  	function getAa03Err(rm){
  	  alert(rm.detailMessage);
  	}  
  	//保存
  	function save(){
  	  odin.submit(document.yearParaForm,doSuccess,null);
  	}	
  		function doSuccess(rm){
  		odin.alert("保存成功!");
  		getYearAll();
  	}  
  	//清屏
  	function reset(){
  	  odin.reset();
  	}	
  	//新增
  	function add(){
    	document.all.eaz074.value = 0;
   	    document.all.aae001.value = "";
   	    document.all.aae041.value = "";
   	    document.all.aae042.value = "";
   	    odin.setSelectValue("eaa024","10"); 	  
  	}


