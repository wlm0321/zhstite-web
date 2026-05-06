//ODA Generated JavaScript Stub for CareerSuspensionVS.java.seledai
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seledaiStub.js"></script>
function seledai(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/careerSuspension/SeledaiAction.do?method=seledai',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

