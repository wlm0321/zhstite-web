//ODA Generated JavaScript Stub for JBInsuredEndVS.java.findPersonJBBZ
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonJBBZStub.js"></script>
function findPersonJBBZ(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbinsuredend/FindPersonJBBZAction.do?method=findPersonJBBZ',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

