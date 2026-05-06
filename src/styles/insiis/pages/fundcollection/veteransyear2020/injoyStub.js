//ODA Generated JavaScript Stub for FreelanceFillYear2020VS.java.injoy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="injoyStub.js"></script>
function injoy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/freelancefillyear2020/InjoyAction.do?method=injoy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

