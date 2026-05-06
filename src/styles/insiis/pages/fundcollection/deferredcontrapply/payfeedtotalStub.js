//ODA Generated JavaScript Stub for DeferredContrApplyVS.java.payfeedtotal
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="payfeedtotalStub.js"></script>
function payfeedtotal(aac001,aae140,begin,end,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapply/PayfeedtotalAction.do?method=payfeedtotal',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

