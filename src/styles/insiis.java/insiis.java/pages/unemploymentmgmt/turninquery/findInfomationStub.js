//ODA Generated JavaScript Stub for TurnInQueryVS.java.findInfomation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfomationStub.js"></script>
function findInfomation(ejc001,aac001,aa,bb,eac170,eac071,ejc003,aac077,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc001 = ejc001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aa = aa;
  ODA_TRANSMIT_OBJECT.bb = bb;
  ODA_TRANSMIT_OBJECT.eac170 = eac170;
  ODA_TRANSMIT_OBJECT.eac071 = eac071;
  ODA_TRANSMIT_OBJECT.ejc003 = ejc003;
  ODA_TRANSMIT_OBJECT.aac077 = aac077;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/turninquery/FindInfomationAction.do?method=findInfomation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

