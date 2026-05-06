//ODA Generated JavaScript Stub for FpAcquisitionVerifyVS.java.applyQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="applyQueryStub.js"></script>
function applyQuery(qfadto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qfadto = qfadto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/fpacquisitionverify/ApplyQueryAction.do?method=applyQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

