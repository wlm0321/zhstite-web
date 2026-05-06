//ODA Generated JavaScript Stub for VirtualEnterpriseQueryVS.java.findInfomation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfomationStub.js"></script>
function findInfomation(aac001,aab004,aae216,aae216_1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aab004 = aab004;
  ODA_TRANSMIT_OBJECT.aae216 = aae216;
  ODA_TRANSMIT_OBJECT.aae216_1 = aae216_1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/virtualenterprisequery/FindInfomationAction.do?method=findInfomation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

