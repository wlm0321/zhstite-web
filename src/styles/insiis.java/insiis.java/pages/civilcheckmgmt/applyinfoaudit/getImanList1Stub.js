//ODA Generated JavaScript Stub for ApplyInfoAuditVS.java.getImanList1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImanList1Stub.js"></script>
function getImanList1(opseno,aaa121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.opseno = opseno;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/applyinfoaudit/GetImanList1Action.do?method=getImanList1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

