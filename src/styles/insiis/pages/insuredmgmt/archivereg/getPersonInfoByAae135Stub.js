//ODA Generated JavaScript Stub for ArchiveRegVS.java.getPersonInfoByAae135
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoByAae135Stub.js"></script>
function getPersonInfoByAae135(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivereg/GetPersonInfoByAae135Action.do?method=getPersonInfoByAae135',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

