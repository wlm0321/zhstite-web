//ODA Generated JavaScript Stub for InsureRegVS.java.checkaaz001two
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkaaz001twoStub.js"></script>
function checkaaz001two(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/Checkaaz001twoAction.do?method=checkaaz001two',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

