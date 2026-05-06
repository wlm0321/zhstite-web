//ODA Generated JavaScript Stub for LandtransOrgInfoAlterVS.java.getOrg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgStub.js"></script>
function getOrg(eab009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransorginfoalter/GetOrgAction.do?method=getOrg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

