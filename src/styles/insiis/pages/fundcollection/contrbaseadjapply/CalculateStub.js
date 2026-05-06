//ODA Generated JavaScript Stub for ContrBaseAdjEventVS.java.Calculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="CalculateStub.js"></script>
function Calculate(list,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.list = list;
  //alert(odin.encode(ODA_TRANSMIT_OBJECT));
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/CalculateAction.do?method=Calculate',
	  			{_ODA_TRANSMIT_OBJECT:ODA_TRANSMIT_OBJECT},succfun,failfun);
}

