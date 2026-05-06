//ODA Generated JavaScript Stub for SuburbiaInsure222VS.java.calc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcStub.js"></script>
function calc(aae007,aae008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae007 = aae007;
  ODA_TRANSMIT_OBJECT.aae008 = aae008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/suburbiainsure222/CalcAction.do?method=calc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

