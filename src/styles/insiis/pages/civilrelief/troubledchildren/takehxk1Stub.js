//ODA Generated JavaScript Stub for TroubledchildrenVS.java.takehxk1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takehxk1Stub.js"></script>
function takehxk1(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilrelief/troubledchildren/Takehxk1Action.do?method=takehxk1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

