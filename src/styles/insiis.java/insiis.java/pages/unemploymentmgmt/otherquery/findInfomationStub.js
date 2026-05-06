//ODA Generated JavaScript Stub for OtherQueryVS.java.findInfomation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfomationStub.js"></script>
function findInfomation(ejc014,aac001,aa,bb,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc014 = ejc014;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aa = aa;
  ODA_TRANSMIT_OBJECT.bb = bb;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/otherquery/FindInfomationAction.do?method=findInfomation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

