//ODA Generated JavaScript Stub for UnemploymentRegAlterVS.java.retriveAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveAac001Stub.js"></script>
function retriveAac001(ejc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc001 = ejc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/RetriveAac001Action.do?method=retriveAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

