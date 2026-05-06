//ODA Generated JavaScript Stub for DoubleLowBackVS.java.getAc43Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAc43InfoStub.js"></script>
function getAc43Info(eaz035,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz035 = eaz035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/doublelowback/GetAc43InfoAction.do?method=getAc43Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

