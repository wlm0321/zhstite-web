
//function pageOnLoad(){
//		if(obj.aaz107!=""&&obj.aaz107!=null){
//			document.all.aaz107.value = obj.aaz107;
//			document.all.akb020.value = obj.akb020;
//			document.all.aae044.value = obj.aae044;
//			document.all.akb020.readOnly=true;
//			
//	 		 document.all('aaa027_combo').readOnly = true
//	 	     odin. setComboReadOnly ('aaa027',true);
//	         document.all('eae055_combo').readOnly = true
//	 	     odin. setComboReadOnly ('eae055',true);
// 
//		    document.all.aae005.value = obj.aae005;
//	      getIme1();
//		 
//			document.all.aae100.value = obj.aae100;
//			document.all.aae005.value = obj.aae005;
//			 
//			document.all.aae006.value = obj.aae006;
//			document.all.aae007.value = obj.aae007;
// 
//	 
//		} 
//	}

function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa027','EAE056',null,filter);
		odin.setSelectValue("aaa027","");
	}
	
	    function aaa027Change(){
      	var aaa027 = document.all.aaa027.value;
          	getAkb020(aaa027,getAkb020Success,null,null,null);
      }
      
      	function getAkb020Success(response){
		document.all.akb020.value = response.data.akb020;
	}
		function getIme1(){
		var ekz021;
		ekz021=document.all.aae044.value;
		if(ekz021!=""){ 
			getIme(ekz021,getImeSuccess,null);
		}
	}
	    

	function getImeSuccess(response){
		 //  document.all.akb022.disabled = true;
	    document.all.aka020.value=response.data.aka020;
	    document.all.aka021.value=response.data.aka021;		
	}
	function getakb022(){
		if(document.all.akb022.value==5||document.all.akb022.value==6){	
//		odin.setSelectValue("akb022",obj.akb022);
//		document.all('akb022_combo').readOnly = true ;
//	 	odin. setComboReadOnly ('akb022',true);
 		document.getElementById("akb022").disabled = true;
		}
		
	}
	
	function doSave(){
	 
	    odin.submit(document.OutMedOrgMgmtForm,doSaveSuccess,null);
	}
	function doSaveSuccess(){
		alert("保存成功！");
		window.returnValue="1111";
	}
	
	

