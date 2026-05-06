//ODA Generated JavaScript Stub for RelativeNursingClacVS.java.rollback
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollbackStub.js"></script>
function rollback(eaz035,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz035 = eaz035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingClac/RollbackAction.do?method=rollback',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

