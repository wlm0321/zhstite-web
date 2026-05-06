//ODA Generated JavaScript Stub for ContrBaseSubmitVS.java.getSubmitBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSubmitBaseStub.js"></script>
function getSubmitBase(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbasesubmit/GetSubmitBaseAction.do?method=getSubmitBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

