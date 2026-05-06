//ODA Generated JavaScript Stub for FarmerWorkerQueryVS.java.findInfomation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfomationStub.js"></script>
function findInfomation(aac001,aae135,aac003,ejc001,aa,bb,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.ejc001 = ejc001;
  ODA_TRANSMIT_OBJECT.aa = aa;
  ODA_TRANSMIT_OBJECT.bb = bb;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/farmerworkerquery/FindInfomationAction.do?method=findInfomation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

