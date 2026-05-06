//ODA Generated JavaScript Stub for ContrBaseAdjEventVS.java.getInsur
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsurStub.js"></script>
function getInsur(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/GetInsurAction.do?method=getInsur',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

