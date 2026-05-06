//ODA Generated JavaScript Stub for LandtransOrgQueryVS.java.getOrgBasic
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgBasicStub.js"></script>
function getOrgBasic(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransorgquery/GetOrgBasicAction.do?method=getOrgBasic',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

