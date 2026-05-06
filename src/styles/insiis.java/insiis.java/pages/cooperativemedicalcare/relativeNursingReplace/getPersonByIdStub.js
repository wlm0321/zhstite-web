//ODA Generated JavaScript Stub for RelativeNursingReplaceVS.java.getPersonById
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonByIdStub.js"></script>
function getPersonById(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingReplace/GetPersonByIdAction.do?method=getPersonById',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

