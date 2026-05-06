//ODA Generated JavaScript Stub for BillReferVS.java.getOrgBillInfoByModuleid
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgBillInfoByModuleidStub.js"></script>
function getOrgBillInfoByModuleid(moduleid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.moduleid = moduleid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/GetOrgBillInfoByModuleidAction.do?method=getOrgBillInfoByModuleid',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

