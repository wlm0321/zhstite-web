//ODA Generated JavaScript Stub for DataOfArrearageUnitVS.java.getOrgPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgPersonStub.js"></script>
function getOrgPerson(aaz001,aae100,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae100 = aae100; 
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/dataofarrearageunitcl/GetOrgPersonAction.do?method=getOrgPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

