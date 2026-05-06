//ODA Generated JavaScript Stub for ReimburseRefundVS.java.refund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="refundStub.js"></script>
function refund(qemDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburserefund/RefundAction.do?method=refund',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

