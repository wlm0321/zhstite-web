//ODA Generated JavaScript Stub for DataOfArrearageUnitVS.java.getOrgPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgPersonStub.js"></script>
function getOrgPerson(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002; 
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/dataofarrearageunit/GetOrgPersonAction.do?method=getOrgPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

