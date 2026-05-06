//ODA Generated JavaScript Stub for BillReferVS.java.getOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoStub.js"></script>
function getOrgInfo(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/GetOrgInfoAction.do?method=getOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

