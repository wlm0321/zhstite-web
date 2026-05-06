//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.findEac044
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findEac044Stub.js"></script>
function findEac044(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/FindEac044Action.do?method=findEac044',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

