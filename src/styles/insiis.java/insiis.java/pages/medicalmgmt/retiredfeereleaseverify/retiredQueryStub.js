//ODA Generated JavaScript Stub for RetiredfeereleaseverifyVS.java.retiredQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retiredQueryStub.js"></script>
function retiredQuery(eke054,eke084,eaz002,eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.eke084 = eke084;
  ODA_TRANSMIT_OBJECT.eaz002 = eaz002;
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/feereleasecal/RetiredQueryAction.do?method=retiredQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

