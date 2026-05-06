//ODA Generated JavaScript Stub for InsureRegVS.java.getAaa149value
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaa149valueStub.js"></script>
function getAaa149value(aaa100,aaa102,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa100 = aaa100;
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetAaa149valueAction.do?method=getAaa149value',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

