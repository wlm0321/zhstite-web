//ODA Generated JavaScript Stub for JBAgricQueryVS.java.seleAcn1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleAcn1Stub.js"></script>
function seleAcn1(enc110,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.enc110 = enc110;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbagricquery/SeleAcn1Action.do?method=seleAcn1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

