//ODA Generated JavaScript Stub for BatchCivilAdminRegVS.java.saveInfoToKc61
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveInfoToKc61Stub.js"></script>
function saveInfoToKc61(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/batchciviladminreg/SaveInfoToKc61Action.do?method=saveInfoToKc61',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

