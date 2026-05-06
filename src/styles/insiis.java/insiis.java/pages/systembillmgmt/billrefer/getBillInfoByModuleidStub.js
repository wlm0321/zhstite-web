//ODA Generated JavaScript Stub for BillReferVS.java.getBillInfoByModuleid
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBillInfoByModuleidStub.js"></script>
function getBillInfoByModuleid(moduleid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.moduleid = moduleid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/GetBillInfoByModuleidAction.do?method=getBillInfoByModuleid',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

