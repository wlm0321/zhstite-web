//ODA Generated JavaScript Stub for ShixishengpiliangVS.java.checkpiliang
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkpiliangStub.js"></script>
function checkpiliang(ac01Data,aac012,aaz001,ab02Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ac01Data = ac01Data;
  ODA_TRANSMIT_OBJECT.aac012 = aac012;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.ab02Data = ab02Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/shixishenglaorengpiliang/CheckpiliangAction.do?method=checkpiliang',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

