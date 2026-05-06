
 /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(response){

	  document.all.aac001.value = response.aac001;
	  document.all.aac003.value = response.aac003;
	  document.all.aae135.value = response.aae135;
	  document.all.eac001.value = response.eac001;
	}
	
	function doReset(){
    	odin.reset();
    }
    
    
    function save(){
		odin.submit(ShbxtfqcForm,doSuccess,null);
	}
	
	function doSuccess(response){
	    alert("保存成功");
  		odin.reset();
	}
	
	
	function doCount(){
	  var dto={};
	  dto.aae140_10 = document.all.aae140_10.value;
	  dto.aae140_20 = document.all.aae140_20.value;
	  dto.aae140_30 = document.all.aae140_30.value;
	  dto.aae140_40 = document.all.aae140_40.value;
	  dto.aae140_50 = document.all.aae140_50.value;
	  dto.aae140_11 = document.all.aae140_11.value;
	  computeMedAccount(dto,doCountSucc,doCountFail,null);
	}
	
	
	function doCountSucc(response){
		document.all.aae140_10.value=response.data.aae140_10;
		document.all.aae140_20.value=response.data.aae140_20;
		document.all.aae140_30.value=response.data.aae140_30;
		document.all.aae140_40.value=response.data.aae140_40;
		document.all.aae140_50.value=response.data.aae140_50;
		document.all.aae140_11.value=response.data.aae140_11;
		document.all.totle.value=response.data.totle;
	}
	
	function doCountFail(response){
	}
	
	function orgSearch(){
       
    }
	
	
	function getUnits(response){

     }
    
		

