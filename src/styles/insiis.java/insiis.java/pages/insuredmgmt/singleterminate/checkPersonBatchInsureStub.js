//ODA Generated JavaScript Stub for SingleterminateVS.java.checkPersonBatchInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
function checkPersonBatchInsure(ac01Data,aaz001,aae030,ab02Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.ab02Data = ab02Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/singleterminate/CheckPersonBatchInsureAction.do?method=checkPersonBatchInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

