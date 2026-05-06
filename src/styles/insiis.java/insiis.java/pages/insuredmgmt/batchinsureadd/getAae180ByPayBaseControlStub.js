//ODA Generated JavaScript Stub for BatchInsureAddVS.java.getAae180ByPayBaseControl
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae180ByPayBaseControlStub.js"></script>
function getAae180ByPayBaseControl(ab02Data,aae180,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab02Data = ab02Data;
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsureadd/GetAae180ByPayBaseControlAction.do?method=getAae180ByPayBaseControl',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

